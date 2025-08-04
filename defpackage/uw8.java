package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.method.LinkMovementMethod;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class uw8 extends jgd implements yw8 {
    public final qn8 X;
    public final u16 Y;
    public final hg6 Z;
    public final lv1 w0;
    public final k26 x0;
    public final xw6 y0;
    public final s16 z0;

    public uw8(ExecutorService executorService, k09 k09Var, h87 h87Var, ig6 ig6Var, lv1 lv1Var, rp0 rp0Var, ss8 ss8Var, a09 a09Var) {
        super(executorService);
        this.X = k09Var;
        this.Y = h87Var;
        this.Z = ig6Var;
        this.w0 = lv1Var;
        this.x0 = rp0Var;
        this.y0 = ss8Var;
        this.z0 = a09Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: I, reason: merged with bridge method [inline-methods] */
    public final void y(chd chdVar) {
        chdVar.D();
        gg6 gg6Var = chdVar instanceof gg6 ? (gg6) chdVar : null;
        if (gg6Var != null) {
            ig6 ig6Var = (ig6) this.Z;
            ig6Var.getClass();
            ((ao8) gg6Var).J();
            ig6Var.b.remove(gg6Var);
        }
    }

    public final int J(long j) {
        int iAbs;
        List listB = b();
        int size = listB.size();
        int i = 0;
        p23.E(listB.size(), 0, size);
        int i2 = size - 1;
        while (true) {
            if (i > i2) {
                iAbs = -(i + 1);
                break;
            }
            iAbs = (i + i2) >>> 1;
            int iIntValue = Integer.valueOf(hhd.p(((MessageModel) listB.get(iAbs)).c, j)).intValue();
            if (iIntValue >= 0) {
                if (iIntValue <= 0) {
                    break;
                }
                i2 = iAbs - 1;
            } else {
                i = iAbs + 1;
            }
        }
        if (iAbs < 0) {
            iAbs = Math.abs(iAbs) - 1;
        }
        az6 az6Var = (az6) o23.Y(iAbs, L());
        return az6Var != null ? (int) (az6Var.a & 4294967295L) : this.o.f.size();
    }

    public final MessageModel K(int i) {
        pg7 pg7VarG = G(i);
        if (pg7VarG instanceof MessageModel) {
            return (MessageModel) pg7VarG;
        }
        return null;
    }

    public final List L() {
        return myc.U(new ij4(myc.L(new es(3, new es(2, this.o.f)), new xz6(21)), 4, new vg0(17)));
    }

    @Override // defpackage.yw8
    public final List b() {
        List listL = L();
        ArrayList arrayList = new ArrayList(q23.H(listL, 10));
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            arrayList.add((MessageModel) this.o.f.get((int) (((az6) it.next()).a & 4294967295L)));
        }
        return arrayList;
    }

    @Override // defpackage.yw8
    public final int f(long j) {
        int i;
        List listB = b();
        int size = listB.size();
        int i2 = 0;
        p23.E(listB.size(), 0, size);
        int i3 = size - 1;
        while (true) {
            if (i2 > i3) {
                i = -(i2 + 1);
                break;
            }
            i = (i2 + i3) >>> 1;
            int iIntValue = Integer.valueOf(hhd.p(((MessageModel) listB.get(i)).c, j)).intValue();
            if (iIntValue >= 0) {
                if (iIntValue <= 0) {
                    break;
                }
                i3 = i - 1;
            } else {
                i2 = i + 1;
            }
        }
        if (i >= 0) {
            return (int) (((az6) L().get(i)).a & 4294967295L);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f6c
    public final void s(b7c b7cVar, int i, List list) {
        qn8 qn8Var;
        chd chdVar = (chd) b7cVar;
        pg7 pg7Var = (pg7) C(i);
        if (!(chdVar instanceof gt8)) {
            if (chdVar instanceof x62) {
                ((x62) chdVar).A((y62) pg7Var);
                return;
            }
            return;
        }
        MessageModel messageModel = (MessageModel) pg7Var;
        gt8 gt8Var = (gt8) chdVar;
        boolean z = gt8Var instanceof ao8;
        ao8 ao8Var = z ? (ao8) gt8Var : null;
        if (ao8Var != null) {
            qn8 qn8Var2 = this.X;
            xn8 xn8Var = new xn8(qn8Var2, ao8Var);
            View view = ao8Var.a;
            a24.Z(view, 300L, xn8Var);
            View view2 = ao8Var.M0;
            if (view2 instanceof ho8) {
                GestureDetector gestureDetector = new GestureDetector(((sn8) view).getContext(), new g33(ao8Var, new yn8(ao8Var, qn8Var2)));
                gestureDetector.setIsLongpressEnabled(true);
                view2.setOnTouchListener(new cg3(gestureDetector, 4));
                view2.setOnClickListener(null);
            } else {
                view2.setOnTouchListener(null);
                a24.Z(view2, 300L, new xn8(ao8Var, qn8Var2));
            }
            i0c i0cVar = view2 instanceof i0c ? (i0c) view2 : null;
            if (i0cVar != null) {
                i0cVar.setOnClickListener(new yn8(qn8Var2, ao8Var));
            }
            eb1 eb1Var = new eb1(qn8Var2, 5, ao8Var);
            view2.setOnLongClickListener(eb1Var);
            ((sn8) view).setOnLongClickListener(eb1Var);
            zq8 zq8Var = view2 instanceof zq8 ? (zq8) view2 : null;
            if (zq8Var != null) {
                zq8 zq8Var2 = zq8Var;
                qn8Var = qn8Var2;
                zq8Var2.setReplyClickListener(new zv(2, qn8Var2, qn8.class, "onReplyClick", "onReplyClick(JJ)V", 0, 26));
                zq8Var2.setForwardClickListener(new h87(1, qn8Var, qn8.class, "onForwardClick", "onForwardClick(Lone/me/messages/list/loader/MessageLink$ForwardModel;)V", 0, 3));
            } else {
                qn8Var = qn8Var2;
            }
            qn8 qn8Var3 = qn8Var;
            zn8 zn8Var = new zn8(qn8Var3, ao8Var);
            wfe wfeVar = view2 instanceof wfe ? (wfe) view2 : null;
            if (wfeVar != null) {
                wfeVar.setTextMessageLinkClickListener(zn8Var);
            }
            jf7 jf7Var = view2 instanceof jf7 ? (jf7) view2 : null;
            if (jf7Var != null) {
                jf7Var.setOnLinkLongClickListener(new w48(qn8Var3, 7, ao8Var));
            }
        }
        ir3 ir3Var = gt8Var instanceof ir3 ? (ir3) gt8Var : null;
        if (ir3Var != null) {
            ir3Var.M0 = this.w0;
        }
        ao8 ao8Var2 = z ? (ao8) gt8Var : null;
        KeyEvent.Callback callback = ao8Var2 != null ? ao8Var2.M0 : null;
        i0c i0cVar2 = callback instanceof i0c ? (i0c) callback : null;
        if (i0cVar2 != null) {
            i0cVar2.setChipObserver(new w48(this, 10, gt8Var));
        }
        gt8Var.F(messageModel, list);
        gg6 gg6Var = gt8Var instanceof gg6 ? (gg6) gt8Var : null;
        if (gg6Var != null) {
            ig6 ig6Var = (ig6) this.Z;
            ig6Var.b.add(gg6Var);
            if (ig6Var.c) {
                ig6Var.c = !((ao8) gg6Var).Q(ig6Var.d, new zv(2, ig6Var, ig6.class, "processText", "processText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", 0, 22));
            }
            ((ao8) ((gg6) gt8Var)).Q(ig6Var.d, new zv(2, this.Z, hg6.class, "processText", "processText(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", 0, 27));
        }
        ao8 ao8Var3 = z ? (ao8) gt8Var : null;
        if (ao8Var3 != null) {
            t97 t97Var = ao8Var3.R0;
            if (t97Var.a()) {
                ((yw6) t97Var.getValue()).setClickListener(this.y0);
            }
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        int i2 = 3;
        int i3 = 7;
        int i4 = 4;
        int i5 = 0;
        int i6 = 1;
        int i7 = 2;
        if (i == a7a.e) {
            w62 w62Var = new w62(viewGroup.getContext());
            x62 x62Var = new x62(w62Var);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
            int iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
            marginLayoutParams.setMargins(iX, iX, iX, iX);
            w62Var.setLayoutParams(marginLayoutParams);
            return x62Var;
        }
        int i8 = (-2013265921) & i;
        if ((i & 256) != 0) {
            Context context = viewGroup.getContext();
            return new y40(context, new sb1(context), i7);
        }
        if (ht8.a(i8, 0)) {
            di5 di5Var = new di5(viewGroup.getContext());
            ir3 ir3Var = new ir3(di5Var);
            di5Var.setMaxWidth(a24.X(276 * dh4.c().getDisplayMetrics().density));
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
            float f = 24;
            marginLayoutParams2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
            marginLayoutParams2.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
            di5Var.setGravity(17);
            di5Var.setLayoutParams(marginLayoutParams2);
            nge ngeVar = nte.a;
            jp2.f.b(di5Var, yq4.b);
            di5Var.setTextAlignment(4);
            di5Var.setGravity(17);
            di5Var.setMovementMethod(LinkMovementMethod.getInstance());
            float f2 = 12;
            float f3 = 4;
            di5Var.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f4 = dh4.c().getDisplayMetrics().density * 12.0f;
            float[] fArr = new float[8];
            while (i5 < 8) {
                fArr[i5] = f4;
                i5++;
            }
            gradientDrawable.setCornerRadii(fArr);
            di5Var.setBackground(gradientDrawable);
            return ir3Var;
        }
        boolean z = (i & 16) != 0;
        u16 u16Var = this.Y;
        if (z) {
            Context context2 = viewGroup.getContext();
            return new y40(context2, new hm3(context2, (h87) u16Var), i2);
        }
        if ((i & 64) != 0) {
            Context context3 = viewGroup.getContext();
            return new y40(context3, new c76(context3), 5);
        }
        if ((i & 512) != 0) {
            Context context4 = viewGroup.getContext();
            return new y40(context4, new ubd(context4, (h87) u16Var), 6);
        }
        if ((i & 32) != 0) {
            Context context5 = viewGroup.getContext();
            return new y40(context5, new qe5(context5), i4);
        }
        if (!ht8.c(i8) && (i & 2) != 0 && !ht8.b(i8)) {
            return new c23(viewGroup.getContext(), (h87) u16Var, 2);
        }
        if (ht8.c(i8) && (i & 2) != 0 && !ht8.b(i8)) {
            return new c23(viewGroup.getContext(), (h87) u16Var, 3);
        }
        if (!ht8.c(i8) && ht8.b(i8)) {
            return new c23(viewGroup.getContext(), (h87) u16Var, 0);
        }
        if (ht8.c(i8) && ht8.b(i8)) {
            return new c23(viewGroup.getContext(), (h87) u16Var, 1);
        }
        if (!ht8.c(i8) && (i & 4) != 0 && !ht8.b(i8)) {
            Context context6 = viewGroup.getContext();
            return new y40(context6, new zid(context6), 11);
        }
        if (ht8.c(i8) && (i & 4) != 0 && !ht8.b(i8)) {
            Context context7 = viewGroup.getContext();
            return new y40(context7, new bjd(context7), 9);
        }
        if (ht8.c(i8)) {
            return new y40(viewGroup.getContext());
        }
        if ((i & 4096) != 0) {
            Context context8 = viewGroup.getContext();
            return new y40(context8, new xk0(context8), i6);
        }
        if ((i & 128) != 0) {
            return new y40(viewGroup.getContext(), new itd(viewGroup.getContext(), new ir7(viewGroup.getContext(), 1)), i3);
        }
        if ((i & 16384) != 0) {
            return new y40(viewGroup.getContext(), new itd(viewGroup.getContext(), new ir7(viewGroup.getContext(), 0)), i3);
        }
        if ((32768 & i) != 0) {
            return new y40(viewGroup.getContext(), new itd(viewGroup.getContext(), new ir7(viewGroup.getContext(), 2)), i3);
        }
        if ((i & 8) != 0) {
            Context context9 = viewGroup.getContext();
            return new y40(context9, new r40(context9, (h87) u16Var, (a09) this.z0), i5);
        }
        if ((65536 & i) != 0) {
            Context context10 = viewGroup.getContext();
            return new y40(context10, new a6f(context10), 10);
        }
        if ((33554432 & i) != 0) {
            return new y40(viewGroup.getContext());
        }
        throw new IllegalStateException(("unsupported view type=" + ht8.e(i8) + " binary=" + Integer.toBinaryString(i)).toString());
    }
}
