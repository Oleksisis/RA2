package dam.m6.uf2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PreguntaPgDAO {
    private Connection conn;

    public PreguntaPgDAO(Connection conn) {
        this.conn = conn;
    }


    public List<Pregunta> getAll() {
        List<Pregunta> preguntes = new ArrayList<>();


        if (conn == null)
            return preguntes;

        String sql = "SELECT id, pregunta, op1, op2, op3, op4, resposta FROM preguntes";

        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM preguntes");

         ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()){
                Pregunta p = new Pregunta(
                    rs.getInt("id"),
                    rs.getString("pregunta"),
                    rs.getString("op1"),
                    rs.getString("op2"),
                    rs.getString("op3"),
                    rs.getString("op4"),
                    rs.getInt("resposta")
                );
                preguntes.add(p);
            }
        } catch(SQLException e) {
            System.out.println("Error obtenint les preguntes: "+e.getMessage());
        }

        return preguntes;
    }

    public void add(Pregunta item) {
        if (conn == null)
            return;

        String sql = "INSERT INTO preguntes (pregunta, op1, op2, op3, op4, resposta) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, item.getPregunta());
            pstmt.setString(2, item.getOp1());
            pstmt.setString(3, item.getOp2());
            pstmt.setString(4, item.getOp3());
            pstmt.setString(5, item.getOp4());
            pstmt.setInt(6, item.getResposta());

            int rows = pstmt.executeUpdate();
            if(rows > 0){
                System.out.println("Pregunta Afegida Correctament");
            }
        } catch(SQLException e) {
            System.out.println("Error obtenint les preguntes: "+e.getMessage());
        }
    }  
}
