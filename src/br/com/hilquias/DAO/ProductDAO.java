package br.com.hilquias.DAO;
import br.com.hilquias.connection.Connection;
import br.com.hilquias.model.Product;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public void registerProduct(Product product) throws SQLException {
        String sql = "INSERT INTO product (name, brand , category , price, stock, vendor) VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = Connection.connect().prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setString(2, product.getBrand());
        ps.setString(3, product.getCategory());
        ps.setBigDecimal(4, product.getPrice());
        ps.setInt(5, product.getStock());
        ps.setString(6, product.getVendor());

        ps.execute();
        ps.close();
    }

    public void listProduct() throws SQLException {
        List<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM product";

        PreparedStatement ps = Connection.connect().prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setBrand(rs.getString("brand"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setStock(rs.getInt("stock"));
            product.setVendor(rs.getString("vendor"));

            System.out.println(product);

            list.add(product);
        }
        rs.close();
        ps.close();

    }

    public void searchId(int id) throws SQLException {
        String sql = "SELECT * FROM product WHERE id = ?";

        PreparedStatement ps = Connection.connect().prepareStatement(sql);

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setName(rs.getString("name"));
            product.setBrand(rs.getString("brand"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setStock(rs.getInt("stock"));
            product.setVendor(rs.getString("vendor"));

            System.out.println(product);

        }

        rs.close();
        ps.close();
    }

    public void updateProduct(Product product) throws SQLException {
        String sql =
                "UPDATE product SET name = ?, brand = ?, category = ?, price = ?, stock = ?, vendor = ? WHERE id = ?";

        PreparedStatement ps = Connection.connect().prepareStatement(sql);

        ps.setString(1, product.getName());
        ps.setString(2, product.getBrand());
        ps.setString(3, product.getCategory());
        ps.setBigDecimal(4, product.getPrice());
        ps.setInt(5, product.getStock());
        ps.setString(6, product.getVendor());
        ps.setInt(7, product.getId());

        ps.executeUpdate();
        ps.close();

    }

    public void deleteProduct(int id) throws SQLException {
        String sql = "DELETE FROM product WHERE id = ?";


        PreparedStatement ps = Connection.connect().prepareStatement(sql);
        ps.setInt(1, id);

        ps.executeUpdate();
        ps.close();

    }
}
