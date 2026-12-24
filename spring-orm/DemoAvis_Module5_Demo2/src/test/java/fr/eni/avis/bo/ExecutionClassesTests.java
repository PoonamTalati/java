package fr.eni.avis.bo;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
@Suite
@SelectClasses({ TestDocument.class, TestIndex.class, TestCoursDocument.class, TestAssociationAvisStagiaire.class,
TestAssociationAvisFormateur.class, TestAssociationAvisCours.class, TestRequetes.class })
public class ExecutionClassesTests {
}
