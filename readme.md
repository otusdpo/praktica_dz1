# UI Autotests for Otus Course Catalog (Citrus + Selenoid)

Проект автоматизированного тестирования веб-интерфейса Otus.ru с использованием интеграционного фреймворка **Citrus** и контейнеризованного браузерного окружения **Selenoid**.

## Технологический стек
* **Java 17**
* **Maven** — сборщик проекта
* **Citrus Framework (4.10.0)** — управление тестовым сценарием и шагами
* **Selenium WebDriver (4.13.0)** — взаимодействие с браузером
* **JUnit 5** — тестовый движок
* **Docker & Selenoid** — изолированный запуск браузеров с поддержкой VNC (видеотрансляции)
* **Spring Context** — поддержка контекста для Citrus

## Реализованные сценарии
Тесты находятся в классе `CourseSearchCitrusTest.java` и демонстрируют работу с ленивой загрузкой (Lazy Loading) динамических элементов SPA-приложений (React/Vue):

1. **Desktop-версия (Chrome):**
    * Запуск браузера в разрешении 1920x1080 внутри Selenoid.
    * Переход в каталог курсов Otus.
    * Умное ожидание загрузки DOM дерева (`WebDriverWait`).
    * Скроллинг страницы через JavaScript для активации подгрузки скрытых карточек.
    * Поиск любого курса по направлению "QA" без привязки к жесткому неймингу.

2. **Mobile-версия (Эмуляция Pixel 2):**
    * Запуск сессии Chrome с включенной мобильной эмуляцией (Mobile Emulation) устройства Pixel 2.
    * Выполнение аналогичного сценария с адаптивной версткой сайта.

---

## Инструкция по локальному запуску

Для работы тестов требуется запущенный локально **Docker** и **Selenoid**. Ниже приведена инструкция по их быстрой настройке.

### Шаг 1: Подготовка окружения
1. Установите и запустите [Docker Desktop](https://www.docker.com/products/docker-desktop/). Убедитесь, что иконка Docker горит зеленым (Engine Running).
2. Установите браузерные образы для Selenoid. Откройте терминал (или PowerShell) и выполните команды скачивания утилиты Configuration Manager (CM) от Aerokube:

**Для Windows (PowerShell):**
```powershell
curl -O -L "[https://github.com/aerokube/cm/releases/latest/download/cm_windows_amd64.exe](https://github.com/aerokube/cm/releases/latest/download/cm_windows_amd64.exe)"
ren cm_windows_amd64.exe cm.exe