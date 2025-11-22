package com.cts;
import com.cts.repository.AccountRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.cts.dao.AccountDAO;
import com.cts.dao.ProductCategoryDAO;
import com.cts.enitity.Category;
import com.cts.enitity.DebitCard;
import com.cts.enitity.Product;
import com.cts.enitity.SavingsAccount;

@SpringBootApplication
public class SpringJpaAccountApplication {

    private final AccountRepository accountRepository;

    SpringJpaAccountApplication(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

	public static void main(String[] args) {
		ApplicationContext ctx=
		SpringApplication.run(SpringJpaAccountApplication.class, args);
//AccountDAO aDao = ctx.getBean(AccountDAO.class);
//		
////		SavingsAccount a = new SavingsAccount();
////	    a.setHolderName("Raj Dash"); a.setBalance(12000); a.setMinimumBalance(1000);
////	    aDao.addAcc(a);;
//		
//		DebitCard card = new DebitCard();
//		card.setCardNumber(10898);
//		card.setCvvNumber(123);
//		card.setExpiry("09/28");
//		aDao.assignDebitCard(card,1 );
ProductCategoryDAO dao = ctx.getBean(ProductCategoryDAO.class);
		
		//add category
//		Category category = new Category();
//		category.setCataName("Utensils"); category.setDescriptions("Sample demo");
//		category = dao.addCategory(category);
//		System.out.println("Category added with Id : "+ category.getCataId());
//		Product product = new Product();
//		product.setProdName("VCR"); product.setStock(10); product.setUnitPrice(23000);
//		product = dao.addProduct(product, 1);
//		System.out.println("Product is added with Id : "+ product.getProdId());
		System.out.println(dao.getCategory(1).getProducts().toString());
		
System.exit(0);
		
	}

}
