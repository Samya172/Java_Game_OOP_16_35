# Java_Game_OOP_16_35

A university Java game project demonstrating object-oriented programming concepts through a small 2D dungeon escape game.

## UML Class Structure

The diagram below shows the main classes, inheritance, interface implementations, and key relationships in the source code.

```mermaid
classDiagram
    direction TB

    class Main {
      +main(args: String[]) void
    }

    class GameWindow {
      +GameWindow()
    }

    class GamePanel {
      -player: Player
      -ground: Rectangle
      -platforms: Rectangle[]
      -coins: List~Coin~
      -spikes: List~Spike~
      -monsters: List~Monster~
      -sawBlades: List~SawBlade~
      -keyItem: KeyItem
      -door: Door
      -level: int
      -coinsCollected: int
      -coinTarget: int
      -gameCompleted: boolean
      +GamePanel()
      -loadLevel(selectedLevel: int) void
      -updateGame() void
      -resetGame() void
      #paintComponent(g: Graphics) void
    }

    class GameObject {
      <<abstract>>
      -position: Vector2D
      -width: int
      -height: int
      +GameObject(x: double, y: double, width: int, height: int)
      +getPosition() Vector2D
      +getWidth() int
      +getHeight() int
      +getBounds() Rectangle
      +update(delta: double)* void
      +render(g2d: Graphics2D)* void
    }

    class Entity {
      <<abstract>>
      #velocity: Vector2D
      +onGround: boolean
      +Entity(x: double, y: double, width: int, height: int)
    }

    class Player {
      +left: boolean
      +right: boolean
      +hasKey: boolean
      +lives: int
      +Player(x: double, y: double)
      +update(delta: double) void
      +jump() void
      +checkLanding(platform: Rectangle, previousY: double) void
      +resetPosition() void
      +prepareForNextLevel() void
      +hasKey() boolean
      +setHasKey(hasKey: boolean) void
      +render(g2d: Graphics2D) void
    }

    class Monster {
      -minX: double
      -maxX: double
      -speed: double
      +Monster(x: double, y: double, minX: double, maxX: double)
      +update(delta: double) void
      +onInteract(player: Player) void
      +render(g2d: Graphics2D) void
    }

    class Interactable {
      <<interface>>
      +onInteract(player: Player)* void
    }

    class Coin {
      -collected: boolean
      +Coin(x: double, y: double)
      +isCollected() boolean
      +onInteract(player: Player) void
      +update(delta: double) void
      +render(g2d: Graphics2D) void
    }

    class KeyItem {
      -collected: boolean
      +KeyItem(x: double, y: double)
      +onInteract(player: Player) void
      +update(delta: double) void
      +render(g2d: Graphics2D) void
    }

    class Door {
      -open: boolean
      +Door(x: double, y: double)
      +onInteract(player: Player) void
      +isOpen() boolean
      +update(delta: double) void
      +render(g2d: Graphics2D) void
    }

    class Spike {
      +Spike(x: double, y: double)
      +onInteract(player: Player) void
      +update(delta: double) void
      +render(g2d: Graphics2D) void
    }

    class SawBlade {
      -speed: double
      -minX: double
      -maxX: double
      +SawBlade(x: double, y: double, minX: double, maxX: double)
      +update(delta: double) void
      +onInteract(player: Player) void
      +render(g2d: Graphics2D) void
    }

    class Vector2D {
      -x: double
      -y: double
      +Vector2D(x: double, y: double)
      +getX() double
      +getY() double
      +setX(x: double) void
      +setY(y: double) void
      +add(dx: double, dy: double) void
    }

    class AssetManager {
      <<utility>>
      -IMAGES: Map~String, Image~
      +loadImage(name: String, path: String)$ void
      +getImage(name: String)$ Image
    }

    class SoundManager {
      <<utility>>
      +play(name: String)$ void
    }

    Main ..> GameWindow : starts
    GameWindow *-- GamePanel : creates
    GamePanel *-- Player : manages
    GamePanel o-- "0..*" Coin : manages
    GamePanel o-- "0..*" Spike : manages
    GamePanel o-- "0..*" Monster : manages
    GamePanel o-- "0..*" SawBlade : manages
    GamePanel o-- "0..1" KeyItem : manages
    GamePanel o-- "1" Door : manages

    Entity --|> GameObject
    Player --|> Entity
    Monster --|> Entity
    Coin --|> GameObject
    KeyItem --|> GameObject
    Door --|> GameObject
    Spike --|> GameObject
    SawBlade --|> GameObject

    Monster ..|> Interactable
    Coin ..|> Interactable
    KeyItem ..|> Interactable
    Door ..|> Interactable
    Spike ..|> Interactable
    SawBlade ..|> Interactable

    GameObject *-- Vector2D : position
    Entity *-- Vector2D : velocity
    Player ..> AssetManager : loads image
    Monster ..> AssetManager : loads image
    Coin ..> AssetManager : loads image
    KeyItem ..> AssetManager : loads image
    Door ..> AssetManager : loads image
    Spike ..> AssetManager : loads image
    SawBlade ..> AssetManager : loads image
    GamePanel ..> AssetManager : loads assets
    GamePanel ..> SoundManager : plays background audio
    Interactable ..> Player : interaction target
    Door ..> Player : checks key
    KeyItem ..> Player : grants key
```

### Relationship notes

- `Player` and `Monster` inherit from `Entity`; `Entity` inherits from the abstract `GameObject` base class.
- Collectibles, the door, and hazards inherit from `GameObject`. These classes and `Monster` implement `Interactable` to respond to player contact.
- `GamePanel` creates and coordinates the player, level objects, collisions, updates, and rendering. `GameWindow` hosts the panel, and `Main` launches the window.
- `GameObject` stores its position as a `Vector2D`. The managers provide shared image and sound loading/playback.
