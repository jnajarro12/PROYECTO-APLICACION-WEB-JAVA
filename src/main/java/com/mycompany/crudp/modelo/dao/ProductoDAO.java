/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crudp.modelo.dao;

import com.mycompany.crudp.config.Conexion;
import com.mycompany.crudp.modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author JordyN
 */
public class ProductoDAO {

    private Connection cn = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;

    public ArrayList<Producto> ListarTodos() {
        ArrayList<Producto> lista = new ArrayList<>();

        try {
            cn = Conexion.getConnection();
            String sql = "select * from producto";
            ps = cn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Producto obj = new Producto();
                obj.setId_producto(rs.getInt("id_producto"));
                obj.setNombre(rs.getString("nombre"));
                obj.setCategoria(rs.getString("categoria"));
                obj.setTalla(rs.getString("talla"));
                obj.setColor(rs.getString("color"));
                obj.setPrecio(rs.getDouble("precio"));
                obj.setStock(rs.getInt("Stock"));

                lista.add(obj);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {

            }
        }
        return lista;
    }//fin metodo listar

    public int registrar(Producto obj) {
        int result = 0;

        try {
            cn = Conexion.getConnection();
            String sql = "INSERT INTO producto(nombre,categoria,talla,color,precio,Stock) VALUES(?,?,?,?,?,?)";
            ps = cn.prepareStatement(sql);
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getCategoria());
            ps.setString(3, obj.getTalla());
            ps.setString(4, obj.getColor());
            ps.setDouble(5, obj.getPrecio());
            ps.setInt(6, obj.getStock());
            result = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {

            }
        }
        return result;
    }//fin metodo guardar

    public int editar(Producto obj) {
        int result = 0;

        try {
            cn = Conexion.getConnection();
            String sql = "UPDATE producto SET nombre=?, categoria=?, talla=?, color=?, precio=?, Stock=? WHERE id_producto=?";
            ps = cn.prepareStatement(sql);
            ps.setString(1, obj.getNombre());
            ps.setString(2, obj.getCategoria());
            ps.setString(3, obj.getTalla());
            ps.setString(4, obj.getColor());
            ps.setDouble(5, obj.getPrecio());
            ps.setInt(6, obj.getStock());
            ps.setInt(7, obj.getId_producto());
            result = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {

            }
        }
        return result;
    }//fin metodo editar

    public int eliminar(int id_producto) {
        int result = 0;

        try {
            cn = Conexion.getConnection();
            String sql = "DELETE FROM producto WHERE id_producto=?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id_producto);
            result = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {

            }
        }
        return result;
    }//fin metodo eliminar

    public Producto buscarPorId(int id_producto) {
        Producto obj = null;
        try {
            cn = Conexion.getConnection();
            String sql = "select * from producto where id_producto = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, id_producto);
            rs = ps.executeQuery();

            if (rs.next()) {
                obj = new Producto();
                obj.setId_producto(rs.getInt("id_producto"));
                obj.setNombre(rs.getString("nombre"));
                obj.setCategoria(rs.getString("categoria"));
                obj.setTalla(rs.getString("talla"));
                obj.setColor(rs.getString("color"));
                obj.setPrecio(rs.getDouble("precio"));
                obj.setStock(rs.getInt("Stock"));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (rs != null) {
                    rs.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {

            }
        }
        return obj;
    }//fin metodo buscar

    public int actualizarStock(int id_producto, int nuevoStock) {
        int result = 0;
        try {
            cn = Conexion.getConnection();
            String sql = "UPDATE producto SET Stock = ? WHERE id_producto = ?";
            ps = cn.prepareStatement(sql);
            ps.setInt(1, nuevoStock);
            ps.setInt(2, id_producto);
            result = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (cn != null) {
                    cn.close();
                }
                if (ps != null) {
                    ps.close();
                }
            } catch (Exception ex) {
            }
        }
        return result;
    }//fin medoto actulizar

    public boolean venderProducto(int id_producto, int cantidad) {
        Producto p = buscarPorId(id_producto);
        if (p == null) {
            return false; // Producto no existe
        }
        if (p.getStock() < cantidad) {
            return false; // No hay suficiente stock
        }

        // Calcular nuevo stock
        int nuevoStock = p.getStock() - cantidad;
        p.setStock(nuevoStock);

        // Actualizar stock en la base de datos
        actualizarStock(p.getId_producto(), nuevoStock); // ✅ usar getter correcto

        return true; // Venta realizada con éxito
    }

}//fin class
