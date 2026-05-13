package dao;

import db.DBConnection;
import model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductDAO {


        public boolean updateStock(int productId,
                           int newStock) {

    String query =
            "UPDATE products SET stock = ? WHERE id = ?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, newStock);
        ps.setInt(2, productId);

        int rows =
                ps.executeUpdate();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}
    public ArrayList<Product> getAllProducts() {

    ArrayList<Product> productList =
            new ArrayList<>();

    String query = "SELECT * FROM products";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            Product product =
                    new Product();

            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getDouble("price"));
            product.setStock(rs.getInt("stock"));

            productList.add(product);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return productList;
}

    public ArrayList<Product> searchProducts(String keyword) {

    ArrayList<Product> productList =
            new ArrayList<>();

    String query =
            "SELECT * FROM products WHERE name LIKE ?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setString(1, "%" + keyword + "%");

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()) {

            Product product =
                    new Product();

            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getDouble("price"));
            product.setStock(rs.getInt("stock"));

            productList.add(product);
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return productList;
}

    public boolean addProduct(Product product) {

        String query =
                "INSERT INTO products(name, category, price, stock) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getPrice());
            ps.setInt(4, product.getStock());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e){
    System.out.println("Error while processing product data.");
}

        return false;
    }


    public Product getProductById(int id) {

    String query =
            "SELECT * FROM products WHERE id = ?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(1, id);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            Product product =
                    new Product();

            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getDouble("price"));
            product.setStock(rs.getInt("stock"));

            return product;
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
}


}