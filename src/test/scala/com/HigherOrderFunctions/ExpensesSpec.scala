package com.HigherOrderFunctions


import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers

class ExpensesSpec extends AnyFlatSpec with Matchers {

  // ---------- taxes ----------
  "taxes" should "multiplicar cada ingreso por 3.19" in {
    val input = List(100.0, 200.0, 50.0)
    val expected = List(319.0, 638.0, 159.5)
    Expenses.taxes(input) shouldBe expected
  }

  it should "devolver lista vacía si la entrada está vacía" in {
    Expenses.taxes(List.empty[Double]) shouldBe List.empty[Double]
  }

  it should "funcionar con un solo elemento" in {
    Expenses.taxes(List(10.0)) shouldBe List(31.9)
  }

  it should "manejar valores negativos" in {
    Expenses.taxes(List(-100.0)) shouldBe List(-319.0)
  }

  // ---------- EnergyBill ----------
  "EnergyBill" should "restar 50 a cada ingreso" in {
    val input = List(100.0, 200.0, 50.0)
    val expected = List(50.0, 150.0, 0.0)
    Expenses.EnergyBill(input) shouldBe expected
  }

  it should "devolver lista vacía si la entrada está vacía" in {
    Expenses.EnergyBill(List.empty[Double]) shouldBe List.empty[Double]
  }

  it should "producir valores negativos si el ingreso es menor que 50" in {
    Expenses.EnergyBill(List(30.0)) shouldBe List(-20.0)
  }

  // ---------- MobilBill ----------
  "MobilBill" should "restar 10 a cada ingreso" in {
    val input = List(100.0, 20.0, 10.0)
    val expected = List(90.0, 10.0, 0.0)
    Expenses.MobilBill(input) shouldBe expected
  }

  it should "devolver lista vacía si la entrada está vacía" in {
    Expenses.MobilBill(List.empty[Double]) shouldBe List.empty[Double]
  }

  it should "producir valores negativos si el ingreso es menor que 10" in {
    Expenses.MobilBill(List(5.0)) shouldBe List(-5.0)
  }
}