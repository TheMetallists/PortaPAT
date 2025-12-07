<img src="graphony/porta1.svg" style="width: 140px;height:auto"  alt="PortaPAT logo"/>

## PortaPAT

#### We know where you hide all your printouts!

#### Winlink client, ported to Android.

This is a port of the cli+web gui Winlink client to Android.
It allows amateur radio operators to send and receive e-mails using
various external modems, like ARDOP, AX.25, VARA and an appropriate radio.

__NOTICE: Any serial-based devices using /dev/tty*, like PACTOR
will not work (yet?) unless you do some root-related magic on your device!__

__NOTICE 2: If you want to leave the app running in the background, you may
need to disable the battery optimisation for the app in your device's settings.
<a href="https://dontkillmyapp.com/">Read more</a>__

__NOTICE 3: Google is planning to implement a new crapware that will prevent
Android users from installing open source freeware apps.
<a href="https://f-droid.org/en/2025/09/29/google-developer-registration-decree.html">Read more</a>
and <a href="https://github.com/zenfyrdev/bootloader-unlock-wall-of-shame">
avoid crapware suppliers
</a>__

__NOTICE 4: You can ignore all this notices if you just use a proper Linux tablet.__

It consists of Java part that is used to launch the Go part as a foreground service.
Once the service is launched you can connect to the app's web gui using
any browser of you choice. Additionally, we have a WebView browser
(uses your device's firmware-embedded chromium) you can open inside the app,
but it is usually limited and we recommend using a proper browser, like Firefox.

F-Droid FAQ:
<ol>
<li><b>Does the app require root permissions?</b>
<ul><li>
No, however untill profile export/import is implemented 
it will be useful to edit the app's /data/data directory contents.
</li></ul>
</li>
<li>
<b>Can it interact with other apps?</b>
<ul><li>
Yes, but most of the apps have to be launched under 
WINE or other kind of emulation, likely on the other device.
</li></ul>
</li>
<li>
<b>How easy is it to use?</b>
<ul><li>
You must have experience with the original PAT app, Linux and a HAM license.
</li></ul>
</li>
</ol>



App version (v0.19.1-0.1) consists of the upstream version (0.19.1) and the port
version a.k.a. subverion that indicates both Java and GO changes

UPDATES: when I have time, I will pull the upstream changes.

### Go sources

See libportapat repo on my GitHub account.

### TODO

<ul>
<li>Implement profile directory import/export to bypass Android's /data directory access permissions</li>
<li>Replace text config editor to GUI-based setting editor</li>
<li>Add Android's GPS support (or post GPSD to android)</li>
<li>Fix VOACAP, "binary not found in PATH" (port it to Android?)</li>
<li>Add a bug-reporting library</li>
</ul>

### Permissions

This software uses following permissions:

- internet - to listen for HTTP connections and interact with Winlink services.
- wakelock - to keep running even if you put the phone away.
- notifications - to display the required Foreground service notification.

### Bug reporting

The app does not yet have a bug reporting library, so you have to provide
ADB logcat traces if you want me to fix bugs. Any issue opened without a way
to reproduce the bug will be closed automatically.

### Thanks to

Thanks to all the people involved in the original PAT project,
starting from LA5NTA.

I am sorry for the port's name:
"It took me three hours to draw that logo, but I couldn't stop grinning."

_Portapat and The Metallists are not affiliated with
The Winlink Development Team, the Winlink 2000 project
or the original PAT client._

### Help needed | Math wizard wanted.

We now have several Winlink clients for android. Cool, right?
Not quite. We need an alternative to VARA, an open-source and
cross-platform one. I do not have enough math/physics knowledge
(and time) to do it alone, and AIs are not yet powerful enough.
If you have the knowledge, required to write VARA replacement,
and enough time and courage to teach DSP to a monkey, but do not
want to do it alone - you are welcome in the GitHub's issues section.

### EMOTIONAL SUPPORT

From time to time I write (port, mostly) HAM software to android,
to make HAMs backpacks lighter. You can donate to increase the
ammount of time I can spend on open source software.

If you want to donate, you have to do this in Bitcoin,
since I prefer to remain anonymous:

- bc1qy633s5me0ytyalgl3ra8k2pgc4eaqcgcl3srwc