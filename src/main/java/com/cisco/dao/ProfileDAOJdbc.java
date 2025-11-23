package com.cisco.dao;


import java.sql.Date;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import com.cisco.beans.Profile;


@Repository
public class ProfileDAOJdbc implements ProfileDAO{
	@Autowired
	private JdbcTemplate jdbcTemp;
	public int save(Profile profile) {
		int status =0;
		String query="insert into profile1(name, dob) values(?,?)";
		status = jdbcTemp.update(query, profile.getName(), Date.valueOf(profile.getDob()));
		return status;
	}
	public List<Profile> findAll(){
		String query ="Select  * from profile1";
		List<Profile> profiles = jdbcTemp.query(query, new BeanPropertyRowMapper<>(Profile.class));
		return profiles;
	}
	public Profile findById(int id) {
		String query =( "Select * from profile1 where id=?");
		Profile profile = jdbcTemp.queryForObject(query, new BeanPropertyRowMapper<>(Profile.class), id);
	    return profile;
	}
	public void deleteById(int id) {
		String query = "delete from profile1 where id =?";
		jdbcTemp.update(query, id);
		
	}


}
