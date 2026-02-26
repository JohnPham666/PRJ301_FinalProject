/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.investorcare.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author khait
 */
public class UserDAO {

    public UserDTO checkLogin(String userName, String password) {
        String sql = "SELECT * FROM [USER] WHERE USERNAME =? AND PASSWORD =?";
        UserDTO acc = null;
        try ( Connection cn = JDBCUtils.getConnection();  PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1,userName);
                ps.setString(2, password);
                
         ResultSet rs = ps.executeQuery();
         if(rs.next()){
             acc = new UserDTO(userName, password, rs.getString("ROLE"));
         }
        } catch (Exception e) {

        }
        return acc;

    }
}
