// RUN_PIPELINE_TILL: FRONTEND

fun <T : Number> foo(): Int = 42

enum class Bound { A, B }
// I excpected here FINAL_UPPER_BOUND warning as Bound implicitly final, but during the run test does not produce anything. Might be an issue?
class C<T : Bound>(val v:T) 

fun test1() {
    when(foo<<!UPPER_BOUND_VIOLATED!>String<!>>()) {
        1 -> <!UNRESOLVED_REFERENCE!>1<!>
        else -> <!UNRESOLVED_REFERENCE!>Unit<!>
    }
}    
    
fun test2(x: Any) {
    when(x) {
        is Int -> {
            val ok: C<out Bound> = C(Bound.A)
            val err: C<<!UPPER_BOUND_VIOLATED!>out String<!>> <!INITIALIZER_TYPE_MISMATCH!>=<!> C(Bound.B)
        }
        else -> {}
    } 
}

open class A
private class B : A()
fun test3(f:Boolean): A {
    when(f) {
       true -> return A()
       else -> return B() // checking the correct cast to the supertype & abscence of smth like EXPOSED_FUNCTION_RETURN_TYPE
    }
}
    

