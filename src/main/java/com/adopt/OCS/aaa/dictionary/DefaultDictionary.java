///**
// * $Id: DefaultDictionary.java,v 1.1 2005/09/04 22:11:00 wuttke Exp $
// * Created on 28.08.2005
// * @author mw
// * @version $Revision: 1.1 $
// */
//package com.adopt.OCS.aaa.dictionary;
//
//import java.io.IOException;
//import java.io.InputStream;
//
//import com.adopt.OCS.aaa.db.DBDictionaryDriver;
//
///**
// * The default dictionary is a singleton object containing
// * a dictionary in the memory that is filled on application
// * startup using the default dictionary file from the
// * classpath resource
// */
//public class DefaultDictionary
//extends MemoryDictionary{
//
//	/**
//	 * Returns the singleton instance of this object.
//	 * @return DefaultDictionary instance
//	 */
//	public static Dictionary getDefaultDictionary() {
//		return instance;
//	}
//
//	/**
//	 * Make constructor private so that a DefaultDictionary
//	 * cannot be constructed by other classes.
//	 */
//	private DefaultDictionary() {
//	}
//
//	private static final String DICTIONARY_RESOURCE = "default_dictionary";
//	private static DefaultDictionary instance = null;
//
//	/**
//	 * Creates the singleton instance of this object
//	 * and parses the classpath ressource.
//	 */
//	static {
//		try {
//			instance = new DefaultDictionary();
//    		//InputStream source = DefaultDictionary.class.getClassLoader().getResourceAsStream(DICTIONARY_RESOURCE);
//			DBDictionaryDriver dictionarydata=new DBDictionaryDriver();
//			InputStream source = dictionarydata.getDictionary();
//			DictionaryParser.parseDictionary(source, instance);
//		} catch (IOException e) {
//			throw new RuntimeException("default dictionary unavailable", e);
//		}
//	}
//
//}
