package com.qa.listeners;
import org.testng.IAnnotationTransformer;import org.testng.annotations.ITestAnnotation;import java.lang.reflect.*;
public class RetryTransformer implements IAnnotationTransformer {@Override public void transform(ITestAnnotation annotation,Class testClass,Constructor constructor,Method method){annotation.setRetryAnalyzer(RetryAnalyzer.class);}}
