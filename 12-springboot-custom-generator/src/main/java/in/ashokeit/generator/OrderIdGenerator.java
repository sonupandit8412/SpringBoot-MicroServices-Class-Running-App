package in.ashokeit.generator;



import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import org.hibernate.HibernateException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class OrderIdGenerator implements IdentifierGenerator{

	
	  @Override
	    public Object generate(SharedSessionContractImplementor session, Object obj) {
	        
		  String prefix="OD";
		  String sufix="";
		  
		  try {
			Connection con=(Connection) session.getSession();
			Statement stmt=con.createStatement();
			String sql="select ordet_id_seq.nextval from dual";
			ResultSet rs=stmt.executeQuery(sql);
			if(rs.next()) {
				int seqval=rs.getInt(1);
				sufix=String.valueOf(seqval);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		  
	        return prefix+sufix;
	  
	  }
	

}
