package defpackage;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class ob8 {
    public va8 X;
    public boolean Y;
    public pb8 Z;
    public final Context a;
    public final lv1 b;
    public final fx c = new fx(11, this);
    public e3 o;
    public boolean w0;

    public ob8(Context context, lv1 lv1Var) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        this.a = context;
        if (lv1Var != null) {
            this.b = lv1Var;
        } else {
            this.b = new lv1(22, new ComponentName(context, getClass()));
        }
    }

    public mb8 c(String str) {
        if (str != null) {
            return null;
        }
        throw new IllegalArgumentException("initialMemberRouteId cannot be null.");
    }

    public abstract nb8 d(String str);

    public nb8 e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("routeId cannot be null");
        }
        if (str2 != null) {
            return d(str);
        }
        throw new IllegalArgumentException("routeGroupId cannot be null");
    }

    public abstract void f(va8 va8Var);

    public final void g(pb8 pb8Var) {
        yb8.b();
        if (this.Z != pb8Var) {
            this.Z = pb8Var;
            if (this.w0) {
                return;
            }
            this.w0 = true;
            this.c.sendEmptyMessage(1);
        }
    }

    public final void h(va8 va8Var) {
        yb8.b();
        if (Objects.equals(this.X, va8Var)) {
            return;
        }
        this.X = va8Var;
        if (this.Y) {
            return;
        }
        this.Y = true;
        this.c.sendEmptyMessage(2);
    }
}
