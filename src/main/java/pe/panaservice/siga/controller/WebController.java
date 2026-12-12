package pe.panaservice.siga.controller;
import pe.panaservice.siga.model.*;
import pe.panaservice.siga.service.AlmacenService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.BindingResult;
import jakarta.validation.Valid;
@Controller
public class WebController {
 private final AlmacenService service;
 public WebController(AlmacenService s){service=s;}
 @GetMapping("/login") public String login(){return "login";}
 @GetMapping("/") public String dashboard(Model model){
  model.addAttribute("total",service.contarMateriales());
  model.addAttribute("stockBajo",service.contarStockBajo());
  model.addAttribute("movimientos",service.ultimosMovimientos());
  return "dashboard";
 }
 @GetMapping("/materiales") public String materiales(Model model){
  model.addAttribute("materiales",service.listarMateriales());
  model.addAttribute("stockBajo",service.contarStockBajo());
  return "materiales";
 }
 @GetMapping("/materiales/nuevo") public String nuevo(Model model){
  model.addAttribute("material",new Material()); model.addAttribute("categorias",service.listarCategorias()); return "material-form";
 }
 @PostMapping("/materiales/guardar") public String guardar(@Valid @ModelAttribute Material material, BindingResult result, Model model){
  if(result.hasErrors()){model.addAttribute("categorias",service.listarCategorias());return "material-form";}
  service.guardar(material); return "redirect:/materiales";
 }
 @GetMapping("/materiales/editar/{id}") public String editar(@PathVariable Long id,Model model){
  model.addAttribute("material",service.buscarMaterial(id).orElseThrow());
  model.addAttribute("categorias",service.listarCategorias());return "material-form";
 }
 @GetMapping("/materiales/eliminar/{id}") public String eliminar(@PathVariable Long id){service.desactivar(id);return "redirect:/materiales";}
 @GetMapping("/movimientos") public String movimientos(Model model){
  model.addAttribute("movimientos",service.ultimosMovimientos());model.addAttribute("materiales",service.listarMateriales());
  model.addAttribute("movimiento",new Movimiento());return "movimientos";
 }
 @PostMapping("/movimientos/registrar") public String registrar(@ModelAttribute Movimiento movimiento,Model model){
  try {service.registrarMovimiento(movimiento);return "redirect:/movimientos";}
  catch(IllegalArgumentException ex){model.addAttribute("error",ex.getMessage());model.addAttribute("movimientos",service.ultimosMovimientos());model.addAttribute("materiales",service.listarMateriales());model.addAttribute("movimiento",movimiento);return "movimientos";}
 }
}
