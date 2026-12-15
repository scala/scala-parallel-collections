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

/** `.par` conversions for types that only exist in Scala 3. */
trait CollectionConvertersVersionSpecific {

  /** `IArray` is an opaque alias of `Array`, so the `Array` conversion does not apply to it.
   *
   *  The elements are copied into a fresh `ParArray`, so mutating the result
   *  cannot affect the immutable source array.
   */
  extension [T](a: IArray[T])
    def par: mutable.ParArray[T] = {
      val copy = new Array[AnyRef](a.length)
      Array.copy(a.asInstanceOf[AnyRef], 0, copy, 0, a.length) // boxes primitive elements
      mutable.ParArray.handoff(copy.asInstanceOf[Array[T]])
    }
}
