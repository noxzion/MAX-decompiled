package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class z66 {
    public static final jlc q = jlc.h;
    public static final jlc r = jlc.g;
    public final Resources a;
    public int b = HttpStatus.SC_MULTIPLE_CHOICES;
    public float c = 0.0f;
    public Drawable d = null;
    public ilc e;
    public Drawable f;
    public ilc g;
    public Drawable h;
    public ilc i;
    public Drawable j;
    public ilc k;
    public ilc l;
    public Drawable m;
    public List n;
    public StateListDrawable o;
    public pgc p;

    public z66(Resources resources) {
        this.a = resources;
        jlc jlcVar = q;
        this.e = jlcVar;
        this.f = null;
        this.g = jlcVar;
        this.h = null;
        this.i = jlcVar;
        this.j = null;
        this.k = jlcVar;
        this.l = r;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    public final y66 a() {
        List list = this.n;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Drawable) it.next()).getClass();
            }
        }
        return new y66(this);
    }
}
