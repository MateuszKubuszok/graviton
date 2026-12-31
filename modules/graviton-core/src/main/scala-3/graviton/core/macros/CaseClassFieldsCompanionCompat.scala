package graviton.core.macros

import graviton.core.macros.internal.CaseClassFieldsMacrosImpl
import hearth.{CrossMacro, CrossMacroBundle}

/** Scala 3 entry point of the shared cross-quotes implementation. */
private[macros] trait CaseClassFieldsCompanionCompat:

  /** Returns the case class field names for `A` at compile time. */
  @CrossMacro
  def names[A]: List[String] = CrossMacroBundle[CaseClassFieldsMacrosImpl](_.deriveNames[A])
