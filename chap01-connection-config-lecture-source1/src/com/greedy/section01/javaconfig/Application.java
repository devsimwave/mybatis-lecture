package com.greedy.section01.javaconfig;

import org.apache.ibatis.datasource.pooled.PooledDataSource;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;

public class Application {
	
	private static String DRIVER = "oracle.jdbc.driver.OracleDriver";
	private static String URL = "jdbc:oracle:thin:@localhost:1521:xe";
	private static String USER = "GREEDYA";
	private static String PASSWORD = "GREEDYA";
	
	public static void main(String[] args) {
		
		//마이바티스 라이브러리 다운 받아서 org.apache.ibatis.mapping.Environment임포트함 
		/*DB 접속에 관한설정
		 * -----------------------
		 * JdbcTransactionFactory : 수동커밋
		 * ManagedTransactionFactory : 자동 커밋
		 * -----------------------
		 * PooledDataSource : ConnectionPool 사용 
		 * (매번 요청할 때 마다 커넥션을 생성하게 되면 느려지니 영역을 만들어놓고 요청하고 반납해서 매번 요청할 필요가 없어짐) 장점 : 빠름 단점 : 설정하는게 복잡함
		 * 
		 * UnpooledDataSource : ConnectionPool 미사용 
		 * ------------------------------------
		 * */
		Environment environment = new Environment("dev"
													, new JdbcTransactionFactory()
													, new PooledDataSource(DRIVER, URL, USER, PASSWORD));
		
		/* 마이바티스를 이용해 DB 접속을 하기 위한 설정정보를 담는 객체*/
		Configuration configuration = new Configuration(environment);
		
		/* 설정 객체에 매퍼 등록 (Mapper는 sql문이다)*/
		configuration.addMapper(Mapper.class);
		
		/* sqlSessionFactory : SqlSession 객체를 생성하기 위한 팩토리 역할을 수행하는 인터페이스
		 * SqlSessionFactoryBuilder : SqlSessionFactory 인터페이스 타입의 하위 구현 객체를 생성하기 위한 빌드 역할 수행
		 * build() : 설정에 대한 정보를 담고 있는 Configuration 타입의 객체 혹은 외부 설정 파일과 연결된 스트림을 매개변수로 전달하면
		 * 			 SqlSessionFactory 인터페이스 타입의 객체를 생성할 시 설정정보를 이요해서 생성하고 그를 반환하는 메소드이다.
		 * */
		SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(configuration);
		
		//SqlSession sqlSession : connection con과 같은 개념
		//수동 설정 두가지 :new JdbcTransactionFactory() sqlSessionFactory.openSession(false); 
		
		/*openSession() : SqlSession 인터페이스 타입의 객체를 반환하는 메소드, boolean 타입을 인자로 전달
		 * false : Connection 인터페이스 타입 객체로 DML을 수행 후 auto commit에 대한 옵션을 false로 지정(권장)
		 * true : Conncetion 인터페이스 타입 객체로 DML을 수행 후 auto commit에 대한 옵션을 true로 지정
		 * */
		
		SqlSession sqlSession = sqlSessionFactory.openSession(false);
		
		/* getMapper() : Configuration에 등록된 매퍼를 동일 타입에 대해 반환하는 메소드*/
		Mapper mapper = sqlSession.getMapper(Mapper.class);
		
		java.util.Date date = mapper.selectSysdate();
		System.out.println(date);
		
		
	}

}
