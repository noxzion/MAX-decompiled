package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class wn8 {
    public final r7e A;
    public final r7e B;
    public final r7e C;
    public final Context a;
    public final String b = wn8.class.getName();
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final dbc h;
    public final r7e i;
    public final r7e j;
    public final r7e k;
    public final r7e l;
    public final r7e m;
    public final r7e n;
    public final r7e o;
    public final r7e p;
    public final r7e q;
    public final r7e r;
    public final r7e s;
    public final r7e t;
    public final r7e u;
    public final r7e v;
    public final r7e w;
    public final r7e x;
    public final r7e y;
    public final r7e z;

    public wn8(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, Context context) {
        this.a = context;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var3;
        this.f = t97Var4;
        this.g = t97Var5;
        final int i = 0;
        this.h = new dbc(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i2 = 2;
        this.i = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i3 = 5;
        this.j = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i4 = 6;
        this.k = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i5 = 7;
        this.l = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i6 = 8;
        this.m = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i6) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i7 = 9;
        this.n = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i7) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i8 = 10;
        this.o = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i8) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i9 = 12;
        this.p = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i9) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i10 = 13;
        this.q = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i11 = 11;
        this.r = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i12 = 14;
        this.s = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i13 = 15;
        this.t = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i14 = 16;
        this.u = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i15 = 17;
        this.v = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i16 = 18;
        this.w = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i17 = 19;
        this.x = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i18 = 20;
        this.y = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i19 = 21;
        this.z = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i19) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i20 = 1;
        this.A = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i20) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i21 = 3;
        this.B = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i21) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
        final int i22 = 4;
        this.C = new r7e(new s16(this) { // from class: tn8
            public final /* synthetic */ wn8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i22) {
                    case 0:
                        return (yq4) ((o4a) this.b.g.getValue()).a.getValue();
                    case 1:
                        Drawable drawableB = gq3.b(this.b.a, z6a.h);
                        if (drawableB != null) {
                            return drawableB;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 2:
                        TextPaint textPaint = new TextPaint();
                        nge ngeVar = jp2.j;
                        wn8 wn8Var = this.b;
                        ngeVar.a(textPaint, wn8Var.a.getResources().getDisplayMetrics(), (yq4) wn8Var.h.getValue());
                        return textPaint;
                    case 3:
                        Drawable drawableB2 = gq3.b(this.b.a, z6a.f);
                        if (drawableB2 != null) {
                            return drawableB2;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 4:
                        Drawable drawableB3 = gq3.b(this.b.a, z6a.e);
                        if (drawableB3 != null) {
                            return drawableB3;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 5:
                        TextPaint textPaint2 = new TextPaint();
                        nge ngeVar2 = jp2.f;
                        wn8 wn8Var2 = this.b;
                        ngeVar2.a(textPaint2, wn8Var2.a.getResources().getDisplayMetrics(), (yq4) wn8Var2.h.getValue());
                        return textPaint2;
                    case 6:
                        TextPaint textPaint3 = new TextPaint();
                        nge ngeVar3 = jp2.g;
                        wn8 wn8Var3 = this.b;
                        ngeVar3.a(textPaint3, wn8Var3.a.getResources().getDisplayMetrics(), (yq4) wn8Var3.h.getValue());
                        return textPaint3;
                    case 7:
                        TextPaint textPaint4 = new TextPaint();
                        nge ngeVar4 = jp2.c;
                        wn8 wn8Var4 = this.b;
                        ngeVar4.a(textPaint4, wn8Var4.a.getResources().getDisplayMetrics(), (yq4) wn8Var4.h.getValue());
                        return textPaint4;
                    case 8:
                        TextPaint textPaint5 = new TextPaint();
                        nge ngeVar5 = jp2.i;
                        wn8 wn8Var5 = this.b;
                        ngeVar5.a(textPaint5, wn8Var5.a.getResources().getDisplayMetrics(), (yq4) wn8Var5.h.getValue());
                        return textPaint5;
                    case 9:
                        return hr1.g(this.b.a.getString(c7a.y0), ":");
                    case 10:
                        return this.b.a.getString(c7a.z0);
                    case 11:
                        return this.b.a.getString(c7a.A0);
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        return this.b.a.getString(c7a.w0);
                    case 13:
                        return this.b.a.getString(c7a.x0);
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        return this.b.a.getString(c7a.v0);
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        Drawable drawableB4 = gq3.b(this.b.a, phc.Q);
                        if (drawableB4 != null) {
                            return drawableB4;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        Drawable drawableB5 = gq3.b(this.b.a, phc.n1);
                        if (drawableB5 != null) {
                            return drawableB5;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case LangUtils.HASH_SEED /* 17 */:
                        Drawable drawableB6 = gq3.b(this.b.a, phc.w0);
                        if (drawableB6 != null) {
                            return drawableB6;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 18:
                        Drawable drawableB7 = gq3.b(this.b.a, phc.q);
                        if (drawableB7 != null) {
                            return drawableB7;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 19:
                        Drawable drawableB8 = gq3.b(this.b.a, phc.y1);
                        if (drawableB8 != null) {
                            return drawableB8;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    case 20:
                        Drawable drawableB9 = gq3.b(this.b.a, phc.g0);
                        if (drawableB9 != null) {
                            return drawableB9;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                    default:
                        Drawable drawableB10 = gq3.b(this.b.a, phc.x1);
                        if (drawableB10 != null) {
                            return drawableB10;
                        }
                        throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
        });
    }

    public final Layout a(wy wyVar) {
        e();
        return f().a(hr1.g((String) this.s.getValue(), ":"), (TextPaint) this.k.getValue(), b(wyVar, 0), 1, false, TextUtils.TruncateAt.END);
    }

    public final int b(wy wyVar, int i) {
        int iA;
        rz rzVar = wyVar.d;
        if (rzVar instanceof gtd) {
            iA = a24.X(((gtd) rzVar).a.w0 * dh4.c().getDisplayMetrics().density) - (a24.X(10 * dh4.c().getDisplayMetrics().density) * 2);
        } else {
            boolean z = rzVar instanceof m40;
            t97 t97Var = this.e;
            if (z) {
                int iIntValue = ((Number) ((p0a) ((jr0) t97Var.getValue())).d.getValue()).intValue();
                float f = 192;
                return (((int) ((me4.p(f, dh4.c().getDisplayMetrics().density, iIntValue) * ((gwf.k(((m40) rzVar).j, 1000L, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS) - 1000) / 29000)) + a24.X(dh4.c().getDisplayMetrics().density * f))) - (a24.X(10 * dh4.c().getDisplayMetrics().density) * 2)) - i;
            }
            iA = ((p0a) ((jr0) t97Var.getValue())).a();
        }
        return iA - i;
    }

    public final Layout c(CharSequence charSequence, wy wyVar, boolean z, boolean z2, boolean z3) {
        e();
        int iB = b(wyVar, a24.X((z ? 52 : 8) * dh4.c().getDisplayMetrics().density));
        if (z2) {
            return xy6.d(this.a, f(), charSequence, iB, g(), new un8(z3, 0));
        }
        return f().a(charSequence, g(), iB, 1, false, TextUtils.TruncateAt.END);
    }

    public final Layout d(Drawable drawable, String str, wy wyVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        udd.d(spannableStringBuilder, "\u200b", new vn8(drawable));
        udd.d(spannableStringBuilder, "\u200b", new wld(a24.X(2 * dh4.c().getDisplayMetrics().density)));
        spannableStringBuilder.append((CharSequence) str);
        SpannedString spannedString = new SpannedString(spannableStringBuilder);
        e();
        return f().a(spannedString, (TextPaint) this.j.getValue(), b(wyVar, a24.X(8 * dh4.c().getDisplayMetrics().density)), 1, false, TextUtils.TruncateAt.END);
    }

    public final void e() {
        dbc dbcVar = this.h;
        if (dbcVar.getValue() != ((o4a) this.g.getValue()).a.getValue()) {
            dbcVar.b();
            boolean zA = this.i.a();
            Context context = this.a;
            if (zA) {
                jp2.j.a(g(), context.getResources().getDisplayMetrics(), (yq4) dbcVar.getValue());
            }
            r7e r7eVar = this.j;
            if (r7eVar.a()) {
                jp2.f.a((TextPaint) r7eVar.getValue(), context.getResources().getDisplayMetrics(), (yq4) dbcVar.getValue());
            }
            r7e r7eVar2 = this.k;
            if (r7eVar2.a()) {
                jp2.g.a((TextPaint) r7eVar2.getValue(), context.getResources().getDisplayMetrics(), (yq4) dbcVar.getValue());
            }
            r7e r7eVar3 = this.l;
            if (r7eVar3.a()) {
                jp2.c.a((TextPaint) r7eVar3.getValue(), context.getResources().getDisplayMetrics(), (yq4) dbcVar.getValue());
            }
            r7e r7eVar4 = this.m;
            if (r7eVar4.a()) {
                jp2.i.a((TextPaint) r7eVar4.getValue(), context.getResources().getDisplayMetrics(), (yq4) dbcVar.getValue());
            }
        }
    }

    public final p97 f() {
        return (p97) this.d.getValue();
    }

    public final TextPaint g() {
        return (TextPaint) this.i.getValue();
    }
}
