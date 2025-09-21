/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Classpackage;

/**
 *
 * @author Shashini
 */
public class PrimaryKeyGenerator {
      private static int lastCreatedId  = 0;
      
    public static synchronized String generatePrimaryKey(String prefix){
         lastCreatedId++;
         return prefix + lastCreatedId;
     }
}
