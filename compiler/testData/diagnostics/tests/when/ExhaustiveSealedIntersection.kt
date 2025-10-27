// LATEST_LV_DIFFERENCE
// RUN_PIPELINE_TILL: FRONTEND
// WITH_STDLIB
// ISSUE: KT-56564

sealed interface A
sealed interface B

class SubA: A
class SubB: B
class SubAandB: A, B

fun test(a: A): Int {
    var i = 0
    i += <!NO_ELSE_IN_WHEN!>when<!>(a) {
        is SubAandB -> 1
    }
    i += <!NO_ELSE_IN_WHEN!>when<!>(a) {
        is <!INCOMPATIBLE_TYPES!>SubB<!> -> 1
        is SubAandB -> 1
    }
    i += when(a) {
        is SubA -> 1
        is SubAandB -> 1
    }
    i += when(a) {
        <!USELESS_IS_CHECK!>is A<!> -> 1
        is SubA -> 1
        is B -> 1
        is <!INCOMPATIBLE_TYPES!>SubB<!> -> 1
        is SubAandB -> 1
    }
    return i
}

fun test(b: B): Int {
    var i = 0
    i += <!NO_ELSE_IN_WHEN!>when<!>(b) {
        is SubAandB -> 1
    }
    i += when(b) {
        is SubB -> 1
        is SubAandB -> 1
    }
    i += <!NO_ELSE_IN_WHEN!>when<!>(b) {
        is <!INCOMPATIBLE_TYPES!>SubA<!> -> 1
        is SubAandB -> 1
    }
    i += when(b) {
        is A -> 1
        is <!INCOMPATIBLE_TYPES!>SubA<!> -> 1
        <!USELESS_IS_CHECK!>is B<!> -> 1
        is SubB -> 1
        is SubAandB -> 1
    }
    return i
}

fun testIntersection(both: A): Int {
    check(both is B)

    var i = 0
    i += <!NO_ELSE_IN_WHEN!>when<!>(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is SubAandB -> 1
    }
    i += when(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is <!INCOMPATIBLE_TYPES!>SubB<!> -> 1
        is SubAandB -> 1
    }
    i += <!NO_ELSE_IN_WHEN!>when<!>(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is SubA -> 1
        is SubAandB -> 1
    }
    i += when(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        <!USELESS_IS_CHECK!>is A<!> -> 1
        is SubA -> 1
        <!USELESS_IS_CHECK!>is B<!> -> 1
        is <!INCOMPATIBLE_TYPES!>SubB<!> -> 1
        is SubAandB -> 1
    }
    return i
}

fun testIntersection(both: B): Int {
    check(both is A)

    var i = 0
    i += <!NO_ELSE_IN_WHEN!>when<!>(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is SubAandB -> 1
    }
    i += <!NO_ELSE_IN_WHEN!>when<!>(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is SubB -> 1
        is SubAandB -> 1
    }
    i += when(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        is <!INCOMPATIBLE_TYPES!>SubA<!> -> 1
        is SubAandB -> 1
    }
    i += when(<!DEBUG_INFO_SMARTCAST!>both<!>) {
        <!USELESS_IS_CHECK!>is A<!> -> 1
        is <!INCOMPATIBLE_TYPES!>SubA<!> -> 1
        <!USELESS_IS_CHECK!>is B<!> -> 1
        is SubB -> 1
        is SubAandB -> 1
    }
    return i
}

// These tests are taken from issue KT-79954, the diagnostics should fail upon issue fix
// Otherwise remove this comment if issue will be marked "As Designed"
fun testIntersectionByValue(both: Any): Int {
    require(both is A && both is B)
    return <!NO_ELSE_IN_WHEN!>when<!>(both) {
        is SubAandB -> 1
    }
}

fun <T> testIntersectionParamType(both: T): Int where T : A, T : B {
    return <!NO_ELSE_IN_WHEN!>when<!>(both) {
        is SubAandB -> 1 
  }
}
/* GENERATED_FIR_TAGS: additiveExpression, assignment, classDeclaration, functionDeclaration, integerLiteral,
interfaceDeclaration, intersectionType, isExpression, localProperty, propertyDeclaration, sealed, smartcast,
whenExpression, whenWithSubject */
