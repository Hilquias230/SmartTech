package br.com.hilquias.controller;

import br.com.hilquias.DAO.ProductDAO;
import br.com.hilquias.model.Product;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class ProductController {
    Product product = new Product();
    ProductDAO dao = new ProductDAO();
    Scanner input = new Scanner(System.in);

    public void addProduct() throws SQLException {
        System.out.print("NOME: ");
        String name = input.nextLine();
        product.setName(name);

        System.out.print("MARCA: ");
        String brand = input.nextLine();
        product.setBrand(brand);

        System.out.print("CATEGORIA: ");
        String category = input.nextLine();
        product.setCategory(category);

        System.out.print("PREÇO: ");
        double price = input.nextDouble();
        input.nextLine();
        product.setPrice(BigDecimal.valueOf(price));

        System.out.print("ESTOQUE: ");
        int stock = input.nextInt();
        input.nextLine();
        product.setStock(stock);

        System.out.print("FORNECEDOR: ");
        String vendor = input.nextLine();
        product.setVendor(vendor);

        dao.registerProduct(product);
    }

    public void viewProduct() throws SQLException {
        dao.listProduct();
    }

    public void viewProductID() throws SQLException {
        System.out.print("DIGITE O ID: ");
        int id = input.nextInt();

        dao.searchId(id);
    }

    public void modifyProduct() throws SQLException {
        System.out.print("NOME:");
        String name = input.nextLine();
        product.setName(name);

        System.out.print("MARCA: ");
        String brand = input.nextLine();
        product.setBrand(brand);

        System.out.print("CATEGORIA: ");
        String category = input.nextLine();
        product.setCategory(category);

        System.out.print("PREÇO: ");
        double price = input.nextDouble();
        input.nextLine();
        product.setPrice(BigDecimal.valueOf(price));

        System.out.print("ESTOQUE: ");
        int stock = input.nextInt();
        input.nextLine();
        product.setStock(stock);

        System.out.print("FORNECEDOR: ");
        String vendor = input.nextLine();
        product.setVendor(vendor);

        System.out.print("DIGITE O ID DO PRODUTO QUE DESEJA MUDAR: ");
        int id = input.nextInt();
        input.nextLine();
        product.setId(id);

        dao.updateProduct(product);
    }

    public void removeProduct() throws SQLException {
        System.out.print("DIGITE O ID DO PRODUTO QUE DESEJA EXCLUIR: ");
        int id = input.nextInt();
        dao.deleteProduct(id);
    }
}
