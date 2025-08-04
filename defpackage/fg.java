package defpackage;

import android.os.Looper;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class fg {
    public static final ThreadLocal i = new ThreadLocal();
    public final otf e;
    public afc h;
    public final kgd a = new kgd(0);
    public final ArrayList b = new ArrayList();
    public final lhd c = new lhd(2, this);
    public final b d = new b(7, this);
    public boolean f = false;
    public float g = 1.0f;

    public fg(otf otfVar) {
        this.e = otfVar;
    }

    public final boolean a() {
        otf otfVar = this.e;
        otfVar.getClass();
        return Thread.currentThread() == ((Looper) otfVar.b).getThread();
    }
}
