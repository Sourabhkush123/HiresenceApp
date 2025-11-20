package hiresenceapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import hiresenceapp.dbutils.DBConnection;
import hiresenceapp.pojo.ResumeAnalysisLogsPojo;
public class ResumeAnalysisLogDao {
     public static List<ResumeAnalysisLogsPojo> getLogsByUser(int userId)throws Exception{
    	 Connection conn=null;
    	 PreparedStatement ps=null;
    	 ResultSet rs=null;
    	 try {
    		 List<ResumeAnalysisLogsPojo> list=new ArrayList<>();
    		 conn=DBConnection.getConnection();
    		 String sql="select * from  resume_analysis_logs where user_id=? ORDER BY created_at DESC";
    		 ps=conn.prepareStatement(sql);
    		 ps.setInt(1, userId);
    		 rs=ps.executeQuery();
    		 while(rs.next()) {
    			 list.add(new ResumeAnalysisLogsPojo(
    					 rs.getInt("id"),
    					 rs.getInt("user_id"),
    					 rs.getString("result_json"),
    					 rs.getString("created_at") 
    					 ));
    			 System.out.println(rs.getInt("id"));
    			 System.out.println(rs.getInt("user_id"));
    			 System.out.println(rs.getString("result_json"));
    			 System.out.println(rs.getString("created_at"));
    		 }
    		return list; 
    	 }finally {
    		 if(ps!=null)
    			 ps.close();
    		 if(rs!=null)
    			 rs.close();
    	 }
     }
     public static void saveLog(int userId,String resultJson)throws Exception{
    	 Connection conn=null;
    	 PreparedStatement ps=null;
    	
    	 try {
    		 conn=DBConnection.getConnection();
    		 String sql="insert into resume_analysis_logs(user_id,result_json) values(?,?) ";
    		 ps=conn.prepareStatement(sql);
    		 ps.setInt(1, userId);
    		 ps.setString(2,resultJson);
    		 ps.executeUpdate();
    		System.out.println("sourabh ");
    		
    	 }finally {
    		 if(ps!=null)
    			 ps.close();
    		 
    	 }
     }
     
}
