package graviton.core.macros

import graviton.core.macros.internal.HearthDebugMacrosImpl
import hearth.{CrossMacro, CrossMacroBundle}

/** Scala 3 entry point of the shared cross-quotes implementation. */
private[macros] trait HearthDebugCompanionCompat:

  /** Returns a stable-ish compile-time type name for `A`. */
  @CrossMacro
  def typeName[A]: String = CrossMacroBundle[HearthDebugMacrosImpl](_.typeNameExpr[A])
