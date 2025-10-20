package com.fdmgroup.designpatternexercises;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UtilityTests {

	@Test
	void twoInstanceOfUtilityClass_HasSameReference_WhenCreatedWithUtilitySingleton_ByCallingGetInstance() {
		Utility instance1 = Utility.getUtilityInstance();
		Utility instance2 = Utility.getUtilityInstance();
		
		assertSame(instance1, instance2);
	}

}
	