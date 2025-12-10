import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {
    private final DBConnexion db = new DBConnexion();

    //1
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT id , name FROM product_category";

        try(Connection conn = db.getDBConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), rs.getString("name")));
            }
        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    //2
    public List<Product> getProductList(int page , int size) {
        List<Product> list = new ArrayList<>();
        int offset = (page - 1) *  size;

        String sql = """ 
                SELECT id ,name ,price,creation_datetime\s
                FROM product
                ORDER BY id
                LIMIT ? OFFSET ?
                    """;


        try (Connection conn  = db.getDBConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,size);
            ps.setInt(2,offset);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getTimestamp("creation_datetime").toInstant()
                        ));
            }
        } catch (Exception e)
        {e.printStackTrace();}
            return list;
        }

        //3
        public List<Product> getProductsByCriteria(
                String productName,
                String categoryName,
                Instant creationMin,
                Instant creationMax){
            List<Product> list=new ArrayList<>();
            String sql= """
                    SELECT p.id,p.name,p.price,p.creation_datetime
                    FROM productp
                    LEFT JOIN product_category c ON p.id=c.product_id
                    WHERE 1 = 1
                    """;

            if (productName != null) sql += "AND p.name ILIKE?";
            if (categoryName != null) sql += "AND c.name ILIKE?";
            if (creationMin != null) sql += "AND p.creation_datetime >= ?";
            if (creationMax != null) sql += "AND p.creation_datetime <= ?";

            try(Connection conn = db.getDBConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
                int idx = 1;
                if (productName != null)ps.setString (idx++,"%" + productName + "%");
                if (categoryName != null)ps.setString (idx++,"%" + categoryName + "%");
                if (creationMin != null)ps.setTimestamp (idx++, Timestamp.from(creationMin));
                if (creationMax != null)ps.setTimestamp (idx++, Timestamp.from(creationMax));

                ResultSet rs = ps.executeQuery();
                while(rs.next()){
                    list.add(new Product(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getDouble("price"),
                            rs.getTimestamp("creation_datetime").toInstant()
                    ));
                }
            }catch(Exception e)
            {e.printStackTrace();}

            return list;
        }

        //4
    public List<Product> getProductsByCriteria (
        String productName,
        String categoryName,
        Instant creationMin,
        Instant creationMax,
        int page,
        int size){

        List <Product> filtered = getProductsByCriteria(productName, categoryName, creationMin, creationMax,page,size);

        int from = (page - 1) * size;
        int to = Math.min(from + size, filtered.size());

        if (from >= filtered.size())return new ArrayList<>();

        return filtered.subList(from, to);
    }


}



