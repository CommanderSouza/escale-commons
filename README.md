# Escale commons

The code that Escale's apps made from [Fossify](https://github.com/FossifyOrg) apps share: dialogs, settings
pages, file work and the look. It is a fork of [Fossify Commons](https://github.com/FossifyOrg/commons), used
by [Gallery](https://git.disroot.org/souzaricardo/gallery-android) as a submodule and built together with it.

What it adds is in `commons/src/main/kotlin/org/fossify/commons/escale/`:

- `EscaleLook` reads the palette and the corner size from [Escale](https://git.disroot.org/souzaricardo/escale),
  keeps the last ones, and falls back to the phone's dynamic colours. `EscaleLookReceiver` hears of changes.
- `ResourceTable` turns them into Android resources while the app runs, so layouts name `@color/escale_primary`
  or `@dimen/escale_corner_medium` like any other. The names and their defaults are in
  `res/values/escale.xml`, which has no variants for night or size: Android would prefer those to the values set
  at run time.

Colour settings, donation pages, rating prompts and checks for Fossify's own packages are gone. The package names
stay `org.fossify.commons`, so its fixes can be merged.

## License

GPL-3.0-or-later. See [LICENSE](LICENSE).

## Credits

[Fossify Commons](https://github.com/FossifyOrg/commons) (GPL-3.0) by Naveen Singh and everyone who helps, and
[Simple Commons](https://github.com/SimpleMobileTools/Simple-Commons) (GPL-3.0) by Tibor Kaputa before it.
[Material Symbols](https://github.com/google/material-design-icons) (Apache-2.0) are the icons.
