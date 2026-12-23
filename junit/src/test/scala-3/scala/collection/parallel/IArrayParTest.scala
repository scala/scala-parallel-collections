/*
 * Scala (https://www.scala-lang.org)
 *
 * Copyright EPFL and Lightbend, Inc. dba Akka
 *
 * Licensed under Apache License 2.0
 * (http://www.apache.org/licenses/LICENSE-2.0).
 *
 * See the NOTICE file distributed with this work for
 * additional information regarding copyright ownership.
 */

package scala.collection.parallel

import CollectionConverters._

import org.junit.Test
import org.junit.Assert._

class IArrayParTest {

  @Test
  def primitiveIArray(): Unit = {
    val ia = IArray(1, 2, 3)
    val p: mutable.ParArray[Int] = ia.par
    assertEquals(Seq(2, 4, 6), p.map(_ * 2).seq.toSeq)
    assertEquals(6, p.sum)
  }

  @Test
  def referenceIArray(): Unit = {
    val ia = IArray("a", "b", "c")
    assertEquals(Seq("A", "B", "C"), ia.par.map(_.toUpperCase).seq.toSeq)
  }

  @Test
  def mutatingResultDoesNotAffectSource(): Unit = {
    val ia = IArray("a", "b", "c")
    val p = ia.par
    p(0) = "z"
    assertEquals("a", ia(0))
    assertEquals("z", p(0))
  }

  @Test
  def emptyIArray(): Unit = {
    assertTrue(IArray.empty[Int].par.isEmpty)
  }
}
