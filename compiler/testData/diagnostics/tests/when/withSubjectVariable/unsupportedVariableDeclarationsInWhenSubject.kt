// RUN_PIPELINE_TILL: FRONTEND
// LANGUAGE: +VariableDeclarationInWhenSubject
// DIAGNOSTICS: -UNUSED_VARIABLE -UNUSED_PARAMETER

fun foo(): Any = 42
fun String.bar(): Any = 42


fun testSimpleValInWhenSubject() {
    when (val y = foo()) {
    }
}

fun testValWithoutInitializerWhenSubject() {
    when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val y: Any<!>) {
        is String -> <!DEBUG_INFO_SMARTCAST, UNINITIALIZED_VARIABLE!>y<!>.length
    }
}

fun testVarInWhenSubject() {
    when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>var y = foo()<!>) {
        is String -> <!DEBUG_INFO_SMARTCAST!>y<!>.length
    }
}

fun testDelegatedValInWhenSubject() {
    when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val y by <!UNRESOLVED_REFERENCE!>lazy<!> { 42 }<!>) {
    }
}

fun testExtensionPropertyInWhenSubject() {
    when (val <!DEBUG_INFO_MISSING_UNRESOLVED, LOCAL_EXTENSION_PROPERTY!>Int<!>.a: String = "") {
        "" -> a
    }
}

fun testIllegalOperators() {
    val y = 42	
    when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val <!VARIABLE_WITH_NO_TYPE_NO_INITIALIZER!>x<!><!><!UNRESOLVED_REFERENCE!><!SYNTAX!><!>+=<!>1 <!SYNTAX!>)<!> {
    }
   
    <!EQUALITY_NOT_APPLICABLE!>when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val <!VARIABLE_WITH_NO_TYPE_NO_INITIALIZER!>x<!><!><!SYNTAX!><!> == y<!><!SYNTAX!>)<!> {
    }
   
    <!EQUALITY_NOT_APPLICABLE!>when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val <!VARIABLE_WITH_NO_TYPE_NO_INITIALIZER!>x<!><!><!SYNTAX!><!> != y<!><!SYNTAX!>)<!>{
    }
   
    <!FORBIDDEN_IDENTITY_EQUALS!>when (<!ILLEGAL_DECLARATION_IN_WHEN_SUBJECT!>val <!VARIABLE_WITH_NO_TYPE_NO_INITIALIZER!>x<!><!><!SYNTAX!><!> === y<!><!SYNTAX!>)<!>{
    }
   
    when (val x = <!UNRESOLVED_REFERENCE!>x<!>*y){
    } 
}

/* GENERATED_FIR_TAGS: equalityExpression, funWithExtensionReceiver, functionDeclaration, integerLiteral, isExpression,
localProperty, propertyDeclaration, propertyWithExtensionReceiver, smartcast, stringLiteral, whenExpression,
whenWithSubject */
