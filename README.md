# Smart Traffic Light System - State Pattern Implementation 🚦

Este proyecto es una implementación profesional del **Patrón de Diseño State**, desarrollada para la asignatura de **Patrones de Software** (4º Semestre). El sistema simula un semáforo inteligente que gestiona sus transiciones de estado de forma dinámica y eficiente.

## 📝 Caso de Estudio: Semáforo Inteligente
A diferencia de un sistema convencional basado en condicionales complejos (`if-else`), este proyecto utiliza el **Patrón State** para permitir que el objeto semáforo cambie su comportamiento interno cuando su estado cambia. 

El sistema maneja un ciclo lógico de tráfico y un estado de interrupción de alta prioridad para emergencias.

## 🛠️ Tecnologías Utilizadas
* **Lenguaje:** Java 21
* **Paradigma:** Programación Orientada a Objetos (POO)
* **Interfaz Gráfica:** Java Swing (AWT)
* **Entorno de Desarrollo:** IntelliJ IDEA
* **Control de Versiones:** Git & GitHub

## 🧩 Aplicación del Patrón State
En este diseño, se aplicaron los siguientes componentes:

1. **Context (TrafficLight):** Mantiene la referencia al estado actual y delega las peticiones de cambio.
2. **State Interface (TrafficLightState):** Define el contrato común para todos los estados posibles.
3. **Concrete States (Red, Yellow, Green, Emergency):** Cada clase encapsula la lógica de transición y el comportamiento visual específico.

### Principios SOLID Aplicados:
* **Principio de Responsabilidad Única (SRP):** Cada estado se encarga únicamente de su lógica de negocio y transición.
* **Principio de Abierto/Cerrado (OCP):** Es posible añadir nuevos estados (como un estado de "Mantenimiento") sin modificar las clases existentes.

## 🚀 Características Principales
* **Ciclo de Tráfico Real:** Transiciones fluidas entre Red -> Green -> Yellow.
* **Emergency Override:** Un estado de prioridad que fuerza al sistema a un protocolo de seguridad.
* **Interfaz UX/UI:** Representación visual con efectos de brillo (Glow) para simular luces reales.
* **Código Limpio:** Implementación 100% en inglés técnico siguiendo estándares de la industria.

## ⚙️ Ejecución
Para correr el proyecto localmente:
1. Clonar el repositorio.
2. Abrir el proyecto en IntelliJ IDEA.
3. Ejecutar la clase `TrafficLightGUI` ubicada en el paquete `com.trafficlight.ui`.

---
**Desarrollado por:** Luis Sebastian Diaz  
**Facultad de Ingeniería de Software** - Universidad Cooperativa de Colombia
