// RUN_PIPELINE_TILL: FRONTEND
// LANGUAGE: +WhenGuards
// DIAGNOSTICS: -SENSELESS_COMPARISON, -USELESS_IS_CHECK, -USELESS_CAST, -DUPLICATE_LABEL_IN_WHEN

typealias IntList = List<Int>
data class DoubleHolder(val value: Double)
class NullableStringHolder(val value: String?)
sealed class BooleanHolder(val value: Boolean)
object True : BooleanHolder(true)
object False : BooleanHolder(false)

fun smartCastInGuard(x: Any) {
    when (x) {
        is String -> Unit
        is <!CANNOT_CHECK_FOR_ERASED!>List<Int><!> if <!INTERFACE_AS_FUNCTION!>IntList<!>() == x -> Unit
        is Double if DoubleHolder(x) == DoubleHolder(4.2) -> Unit
        is BooleanHolder if x.value -> Unit
        is NullableStringHolder if x.value != null && x.value.length > 0 -> Unit
        is NullableStringHolder if {x.value != null && x.value.length > 0}() -> Unit
        is NullableStringHolder if x.value != null -> x.value.length
        is NullableStringHolder if run {x.value != null} -> x.value<!UNSAFE_CALL!>.<!>length
        else if x is Boolean && x -> Unit
        else -> Unit
    }
}

fun failingSmartCastInWhen(x: Any, y: String) {
    when (x) {
        "test" if x.<!UNRESOLVED_REFERENCE!>length<!> > 0 -> Unit
        y if x.<!UNRESOLVED_REFERENCE!>length<!> -> Unit
        "test" -> x.<!UNRESOLVED_REFERENCE!>length<!>
        y -> x.<!UNRESOLVED_REFERENCE!>length<!>
    }
}

/* GENERATED_FIR_TAGS: andExpression, classDeclaration, comparisonExpression, equalityExpression, functionDeclaration,
guardCondition, integerLiteral, isExpression, lambdaLiteral, nullableType, objectDeclaration, primaryConstructor,
propertyDeclaration, sealed, smartcast, stringLiteral, whenExpression, whenWithSubject */
