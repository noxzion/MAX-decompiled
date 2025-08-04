package defpackage;

import java.util.concurrent.ExecutorService;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.audio.JavaAudioDeviceModule;

/* loaded from: classes2.dex */
public final class ocd {
    public final ExecutorService a;
    public final xwb b;
    public volatile String c;
    public volatile PeerConnectionFactory d;
    public final es9 e;
    public e3 f;
    public JavaAudioDeviceModule g;
    public EglBase h;
    public final mh9 i;
    public final wka j;

    public ocd(EglBase eglBase, xwb xwbVar, fe1 fe1Var, td4 td4Var) {
        xp0 xp0Var;
        xp0 xp0Var2;
        ExecutorService executorService = gx0.s2;
        this.a = executorService;
        this.b = xwbVar;
        this.i = td4Var;
        this.e = new es9(eglBase.getEglBaseContext(), xwbVar);
        EglBase.Context eglBaseContext = eglBase.getEglBaseContext();
        mn mnVar = fe1Var.w;
        wka wkaVar = new wka(eglBaseContext, mnVar != null && (((xp0Var = (xp0) mnVar.b) != null && xp0Var.a) || ((xp0Var2 = (xp0) mnVar.c) != null && xp0Var2.a)), xwbVar);
        this.j = wkaVar;
        td4Var.b(wkaVar);
        executorService.execute(new ncd(this, eglBase, xwbVar, 0));
    }
}
