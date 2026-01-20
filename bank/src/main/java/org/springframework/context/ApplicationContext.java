package org.springframework.context;

import com.klu.bank.Customer;

public @interface ApplicationContext {

	Customer getBean(String string);

}
