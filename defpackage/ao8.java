package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.List;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public abstract class ao8 extends gt8 implements tp8, gg6 {
    public static final int[] V0 = {R.attr.state_enabled, R.attr.state_pressed};
    public static final int[] W0 = {R.attr.state_enabled};
    public final View M0;
    public long N0;
    public dcf O0;
    public rz P0;
    public final t97 Q0;
    public final t97 R0;
    public final boolean S0;
    public long T0;
    public ValueAnimator U0;

    public ao8(Context context, ViewGroup viewGroup) {
        sn8 sn8Var = new sn8(context);
        super(sn8Var);
        this.M0 = viewGroup;
        this.N0 = -1L;
        this.O0 = dcf.b;
        this.Q0 = ez3.O(3, new ib7(25));
        this.R0 = ez3.O(3, new qk8(1, this));
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        sn8Var.setPaddingRelative(iX, 0, iX, 0);
        rn8 rn8Var = new rn8();
        View view = sn8Var.y0;
        if (view != null) {
            sn8Var.removeView(view);
        }
        sn8Var.y0 = viewGroup;
        sn8Var.addView(viewGroup, rn8Var);
        viewGroup.setClipChildren(false);
        this.S0 = true;
    }

    public static boolean R(ht8 ht8Var, rz rzVar) {
        if (ht8Var == null) {
            return false;
        }
        sy7 sy7Var = rzVar instanceof sy7 ? (sy7) rzVar : null;
        int i = ht8Var.a;
        boolean z = sy7Var != null && sy7Var.c() && ht8.c(i);
        return ((i & 4096) == 0 && (i & 128) == 0 && (i & 16384) == 0 && (32768 & i) == 0 && ((i & 2) == 0 || z) && ((!ht8.b(i) || z) && ((i & 4) == 0 || z))) ? false : true;
    }

    @Override // defpackage.chd
    public void D() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d2  */
    @Override // defpackage.gt8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void F(one.me.messages.list.loader.MessageModel r20, java.util.List r21) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao8.F(one.me.messages.list.loader.MessageModel, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(one.me.messages.list.loader.MessageModel r28) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao8.H(one.me.messages.list.loader.MessageModel):void");
    }

    public final void I(MessageModel messageModel, boolean z) {
        KeyEvent.Callback callback = this.M0;
        if (callback instanceof i0c) {
            i0c i0cVar = (i0c) callback;
            i0cVar.setIsIncoming(messageModel.G0);
            if (!z) {
                i0cVar.setStackFromEnd(!messageModel.G0 && R(new ht8(messageModel.L0), messageModel.y0.d));
            }
            yr8 yr8Var = messageModel.E0;
            if (yr8Var != null) {
                i0cVar.f(yr8Var, z);
            } else {
                i0cVar.q(z);
            }
        }
    }

    public final void J() {
        ValueAnimator valueAnimator = this.U0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        KeyEvent.Callback callback = this.M0;
        jg6 jg6Var = callback instanceof jg6 ? (jg6) callback : null;
        if (jg6Var != null) {
            jg6Var.e(null, null);
        }
    }

    public final ShapeDrawable K() {
        float[] fArrCopyOf;
        Drawable background = this.M0.getBackground();
        on8 on8Var = background instanceof on8 ? (on8) background : null;
        if (on8Var != null) {
            float[] fArr = on8Var.p;
            fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        } else {
            fArrCopyOf = (float[]) this.Q0.getValue();
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArrCopyOf, null, null));
        shapeDrawable.getPaint().setColor(km4.y0.r(this.a).c().a.r);
        shapeDrawable.setAlpha(150);
        return shapeDrawable;
    }

    public final void L(qn8 qn8Var, String str) {
        rz rzVar = this.P0;
        View view = this.M0;
        if (rzVar == null) {
            long j = this.N0;
            k09 k09Var = (k09) qn8Var;
            k09Var.getClass();
            k77[] k77VarArr = MessagesListWidget.b1;
            k09Var.a.v0(j, view);
            return;
        }
        long j2 = this.N0;
        k09 k09Var2 = (k09) qn8Var;
        k09Var2.getClass();
        k77[] k77VarArr2 = MessagesListWidget.b1;
        MessagesListWidget messagesListWidget = k09Var2.a;
        if (messagesListWidget.t0().G(rzVar, j2, str)) {
            return;
        }
        messagesListWidget.v0(j2, view);
    }

    public void M(MessageModel messageModel) {
    }

    public void N(dr0 dr0Var) {
    }

    public void P(j53 j53Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Q(fg6 fg6Var, i26 i26Var) {
        jg6 jg6Var;
        if (fg6Var == null) {
            J();
            return false;
        }
        long j = this.N0;
        long j2 = fg6Var.a;
        View view = this.M0;
        List list = fg6Var.b;
        if (j == j2 && this.U0 != null) {
            jg6Var = view instanceof jg6 ? (jg6) view : null;
            if (jg6Var != null) {
                jg6Var.e(list, i26Var);
            }
        } else {
            if (j != j2) {
                J();
                return false;
            }
            view.setForeground(K());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(K().getAlpha(), 0);
            valueAnimatorOfInt.setStartDelay(300L);
            valueAnimatorOfInt.setDuration(800L);
            valueAnimatorOfInt.addUpdateListener(new c00(12, this));
            valueAnimatorOfInt.addListener(new mf(4, this));
            valueAnimatorOfInt.start();
            this.U0 = valueAnimatorOfInt;
            jg6Var = view instanceof jg6 ? (jg6) view : null;
            if (jg6Var != null) {
                jg6Var.e(list, i26Var);
            }
        }
        return true;
    }

    public final void S(MessageModel messageModel) {
        int i;
        Drawable background = this.M0.getBackground();
        on8 on8Var = background instanceof on8 ? (on8) background : null;
        if (on8Var != null) {
            boolean zB = ir0.b(messageModel.L0 & 2080374784);
            dr0 dr0VarA = km4.y0.r(this.a).a().a(zB);
            boolean z = messageModel.y0.b;
            int i2 = dr0VarA.d.b;
            int i3 = messageModel.L0;
            int i4 = 2080374784 & i3;
            boolean z2 = true;
            if (ir0.c(i4)) {
                i = 1;
            } else if (ir0.a(i4)) {
                i = 2;
            } else if ((1073741824 & i3) != 0) {
                i = 4;
            } else {
                if ((i3 & 536870912) == 0) {
                    throw new IllegalStateException(("unknown bubble type " + ir0.d(i4)).toString());
                }
                i = 3;
            }
            lu7 lu7Var = on8.y;
            boolean z3 = on8Var.c;
            boolean z4 = messageModel.w0;
            boolean z5 = messageModel.x0;
            if (z3 == z4 && on8Var.a == zB && on8Var.x == i && on8Var.d == z5 && hhd.f(on8Var.e, null) && on8Var.f == z) {
                z2 = false;
            }
            on8Var.b = false;
            on8Var.c = z4;
            on8Var.g = i2;
            on8Var.a = zB;
            on8Var.x = i;
            on8Var.d = z5;
            on8Var.e = null;
            on8Var.f = z;
            if (z2) {
                on8Var.b(on8Var.getBounds());
            }
            if (z2) {
                on8Var.invalidateSelf();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.io2
    public final void a(dr0 dr0Var) {
        View view = this.M0;
        yxc yxcVar = view instanceof yxc ? (yxc) view : null;
        gr0 gr0Var = dr0Var.b;
        if (yxcVar != null) {
            yxcVar.setSenderNameColor(gr0Var.g);
        }
        vxc vxcVar = view instanceof vxc ? (vxc) view : null;
        if (vxcVar != null) {
            vxcVar.setAliasColor(gr0Var.e);
        }
        wfe wfeVar = view instanceof wfe ? (wfe) view : null;
        if (wfeVar != null) {
            wfeVar.setTextMessageColors(dr0Var);
        }
        zq8 zq8Var = view instanceof zq8 ? (zq8) view : null;
        if (zq8Var != null) {
            zq8Var.c(dr0Var);
        }
        i0c i0cVar = view instanceof i0c ? (i0c) view : null;
        if (i0cVar != null) {
            i0cVar.k(dr0Var, !R(this.L0, this.P0));
        }
        Drawable background = view.getBackground();
        on8 on8Var = background instanceof on8 ? (on8) background : null;
        if (on8Var != null) {
            s59 s59Var = km4.y0;
            View view2 = this.a;
            int[] iArr = s59Var.r(view2).a().c().a.l;
            k77[] k77VarArr = on8.z;
            on8Var.u.o1(on8Var, k77VarArr[0], iArr);
            on8Var.v.o1(on8Var, k77VarArr[1], s59Var.r(view2).a().f().a.l);
            on8Var.invalidateSelf();
        }
        N(dr0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.io2
    public final void e(j53 j53Var) {
        Paint paint;
        View view = this.M0;
        i04 i04Var = view instanceof i04 ? (i04) view : null;
        if (i04Var != null) {
            i04Var.setDateBackgroundColor(j53Var.a.g);
        }
        Drawable foreground = view.getForeground();
        ShapeDrawable shapeDrawable = foreground instanceof ShapeDrawable ? (ShapeDrawable) foreground : null;
        if (shapeDrawable != null && (paint = shapeDrawable.getPaint()) != null) {
            paint.setColor(km4.y0.r(this.a).c().a.r);
        }
        P(j53Var);
    }
}
