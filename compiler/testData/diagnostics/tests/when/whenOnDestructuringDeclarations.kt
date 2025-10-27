// FIR_IDENTICAL
// RUN_PIPELINE_TILL: FRONTEND

data class A(val p1: Int, val p2: Int)
fun test1(x: Int) {
	val (a, b) = when(x) {
	    1 -> A(1,2)
	    else -> A(x,x)
	}
}

fun test2(x: Any) {
    val (a, b) = <!COMPONENT_FUNCTION_MISSING, COMPONENT_FUNCTION_MISSING!>when(x) {
        is Boolean -> x
        else -> Unit
    }<!>
}

fun test3(x: Any) {
    val(a: String, b: Int) = <!COMPONENT_FUNCTION_RETURN_TYPE_MISMATCH!>when(x) {
        is A -> x
        else -> A(<!ARGUMENT_TYPE_MISMATCH!>x<!>,<!ARGUMENT_TYPE_MISMATCH!>x<!>)
    }<!>    
}

fun test4(a: A) {
    when {
        a.p1 > a.p2 -> { val (x, y) = a }
        else -> { <!INITIALIZER_REQUIRED_FOR_DESTRUCTURING_DECLARATION!>val (x, y)<!> }
    }
}    

