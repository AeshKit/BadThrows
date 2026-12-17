<p align="center">
  <img 
    src="https://raw.githubusercontent.com/AeshKit/BadThrows/main/iconBIG.png"
    width="360"
    style="image-rendering: pixelated;">
</p>

# BadThrows

A Fabric mod that always returns extreme projectile & item force vector values.

This mod is used to test pearl alignments and contraptions that depend upon item scatters & projectiles.

## Usage

This mod must also be installed on the server or used in singleplayer to work. Users of the mod must be operator status to modify the config of a remote server. Mod is off by default.

This mod affects the force vectors of:
* *Player death item scatters*
* *Dispenser & dropper item & projectile drops*
* *Item & tile drops*
* *Thrown projectiles*

All of which are toggleable, including a global toggle for the mod.

The scaler values are used to define how the value is chosen:

* *0 will always return the most extreme throw*
* *1 will result in a random V distribution [ prioritizing extreme values ]*
* *2 will be a uniform distribution.*

The probability distribution for different scaler values is visualized below, where each end of the graph represents an extremum of what's typically a triangle distribution or uniform distribution. 

<p align="left">
  <img
    src="https://raw.githubusercontent.com/AeshKit/BadThrows/media/slider-16x.gif"
    width="530"
    style="image-rendering: pixelated;">
</p>

## Installation

You can install this mod directly through [Modrinth](https://modrinth.com/mod/badthrows) and [CurseForge](https://www.curseforge.com/minecraft/mc-mods/bad-throws/), or grab the latest .jar from [releases](https://github.com/AeshKit/BadThrows/releases/) and copy it into the `/mods/` folder of your Minecraft instance.

## Dependencies

This mod depends on [Fzzy Config](https://modrinth.com/mod/fzzy-config) for configuration (server & client), and [Mod Menu](https://modrinth.com/mod/modmenu) is heavily recommended (client). The dependencies will be automatically installed alongside BadThrows if you download the mod in the Prism Launcher or similar.

# License

```
Copyright (C) 2026  AeshKit

This program is free software; you can redistribute it and/or
modify it under the terms of the GNU General Public License
as published by the Free Software Foundation; version 2.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program; if not, see
<https://www.gnu.org/licenses/>.
```
