package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import one.me.chats.picker.PickerChatController;

/* loaded from: classes.dex */
public final class od1 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ Object w0;
    public final /* synthetic */ Object x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od1(Object obj, t97 t97Var, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.x0 = obj;
        this.Y = t97Var;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                od1 od1Var = new od1((t97) this.Y, (td1) this.x0, (Continuation) obj3, 0);
                od1Var.Z = (Long) obj;
                od1Var.w0 = (CharSequence) obj2;
                jue jueVar = jue.a;
                od1Var.o(jueVar);
                return jueVar;
            case 1:
                od1 od1Var2 = new od1(this.x0, (t97) this.Y, (Continuation) obj3, 1);
                od1Var2.Z = (i22) obj;
                od1Var2.w0 = (tf3) obj2;
                return od1Var2.o(jue.a);
            case 2:
                od1 od1Var3 = new od1((ImageView) this.Y, (TextView) this.x0, (Continuation) obj3, 2);
                od1Var3.Z = (LinearLayout) obj;
                od1Var3.w0 = (pda) obj2;
                jue jueVar2 = jue.a;
                od1Var3.o(jueVar2);
                return jueVar2;
            case 3:
                od1 od1Var4 = new od1((AppCompatImageView) this.Y, (TextView) this.x0, (Continuation) obj3, 3);
                od1Var4.Z = (FrameLayout) obj;
                od1Var4.w0 = (pda) obj2;
                jue jueVar3 = jue.a;
                od1Var4.o(jueVar3);
                return jueVar3;
            case 4:
                od1 od1Var5 = new od1((pk8) this.Y, (String) this.x0, (Continuation) obj3, 4);
                od1Var5.Z = (List) obj;
                od1Var5.w0 = (List) obj2;
                return od1Var5.o(jue.a);
            case 5:
                od1 od1Var6 = new od1((View) this.Y, (PickerChatController) this.x0, (Continuation) obj3, 5);
                od1Var6.Z = (Map) obj;
                od1Var6.w0 = (Map) obj2;
                return od1Var6.o(jue.a);
            case 6:
                od1 od1Var7 = new od1(this.x0, (t97) this.Y, (Continuation) obj3, 6);
                od1Var7.Z = (qja) obj;
                od1Var7.w0 = (zw3) obj2;
                jue jueVar4 = jue.a;
                od1Var7.o(jueVar4);
                return jueVar4;
            case 7:
                od1 od1Var8 = new od1((Drawable) this.w0, (Drawable) this.Y, (GradientDrawable) this.x0, (Continuation) obj3, 7);
                od1Var8.Z = (pda) obj2;
                jue jueVar5 = jue.a;
                od1Var8.o(jueVar5);
                return jueVar5;
            default:
                od1 od1Var9 = new od1((TextView) this.w0, (TextView) this.Y, (Drawable) this.x0, (Continuation) obj3, 8);
                od1Var9.Z = (pda) obj2;
                jue jueVar6 = jue.a;
                od1Var9.o(jueVar6);
                return jueVar6;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        jue jueVar = jue.a;
        Object obj2 = this.x0;
        Object obj3 = this.Y;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                Long l = (Long) this.Z;
                CharSequence charSequence = (CharSequence) this.w0;
                ((xk1) ((t97) obj3).getValue()).getClass();
                String strD = xk1.d(l);
                if (strD != null && !h0e.c0(strD)) {
                    charSequence = ((Object) charSequence) + " · " + strD;
                }
                yk1 yk1Var = new yk1(1, "", charSequence);
                al1 al1Var = ((td1) obj2).D0;
                al1Var.b = yk1Var;
                Iterator it = al1Var.a.iterator();
                while (it.hasNext()) {
                    ((zk1) it.next()).x(yk1Var);
                }
                break;
            case 1:
                wx3.H(obj);
                i22 i22Var = (i22) this.Z;
                tf3 tf3Var = (tf3) this.w0;
                boolean zS = tf3Var != null ? tf3Var.s() : i22Var.E();
                boolean z = (((kb5) ((jb5) ((nn2) obj2).B0.getValue())).s() && i22Var.w()) ? false : true;
                if (i22Var.b.J.b(64)) {
                    break;
                } else if (zS) {
                    break;
                } else if (i22Var.Q()) {
                    break;
                } else if (i22Var.I()) {
                    break;
                } else if (i22Var.P()) {
                    break;
                } else if (i22Var.T()) {
                    break;
                } else {
                    t97 t97Var = (t97) obj3;
                    if (!i22Var.G() || !i22Var.Z() || i22Var.v() || !z || !i22Var.S((f03) t97Var.getValue())) {
                        if (i22Var.G() && i22Var.Z() && !i22Var.v() && z && !i22Var.S((f03) t97Var.getValue())) {
                            break;
                        } else if (i22Var.G() && !i22Var.Z()) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                break;
            case 2:
                wx3.H(obj);
                LinearLayout linearLayout = (LinearLayout) this.Z;
                pda pdaVar = (pda) this.w0;
                pdaVar.getIcon();
                ((ImageView) obj3).setColorFilter(-16745729);
                ((TextView) obj2).setTextColor(-16745729);
                linearLayout.setBackground(new RippleDrawable(ColorStateList.valueOf(pdaVar.c().a.f), null, new ColorDrawable(-65536)));
                break;
            case 3:
                wx3.H(obj);
                FrameLayout frameLayout = (FrameLayout) this.Z;
                pda pdaVar2 = (pda) this.w0;
                s59 s59Var = km4.y0;
                s59Var.r(frameLayout);
                ((AppCompatImageView) obj3).setImageTintList(ColorStateList.valueOf(-16745729));
                s59Var.r(frameLayout);
                ((TextView) obj2).setTextColor(-16745729);
                frameLayout.setForeground(new RippleDrawable(ColorStateList.valueOf(pdaVar2.c().a.f), null, fp5.J0));
                break;
            case 4:
                wx3.H(obj);
                List list = (List) this.Z;
                List list2 = (List) this.w0;
                o23.i0(list, list2);
                pk8 pk8Var = (pk8) obj3;
                String str = (String) obj2;
                break;
            case 5:
                wx3.H(obj);
                Map map = (Map) this.Z;
                Map map2 = (Map) this.w0;
                Iterator it2 = z3d.F(map2.keySet(), map.keySet()).iterator();
                while (true) {
                    PickerChatController pickerChatController = (PickerChatController) obj2;
                    if (!it2.hasNext()) {
                        ty1 ty1Var = new ty1();
                        k77[] k77VarArr = PickerChatController.F0;
                        ty1Var.c(pickerChatController.l0());
                        ty1Var.b(f2a.d0);
                        ire.a((ViewGroup) ((View) obj3), ty1Var);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            if (!hhd.f(map.get(entry.getKey()), entry.getValue())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            long jLongValue = ((Number) entry2.getKey()).longValue();
                            kta ktaVar = (kta) entry2.getValue();
                            pickerChatController.l0().c(jLongValue);
                            pickerChatController.l0().a(jLongValue, ktaVar.b, ktaVar.e, ktaVar.c, ktaVar.d);
                        }
                        break;
                    } else {
                        long jLongValue2 = ((Number) it2.next()).longValue();
                        k77[] k77VarArr2 = PickerChatController.F0;
                        pickerChatController.l0().c(jLongValue2);
                    }
                }
            case 6:
                wx3.H(obj);
                qja qjaVar = (qja) this.Z;
                zw3 zw3Var = (zw3) this.w0;
                grd grdVar = ((nwa) obj2).o;
                do {
                    value = grdVar.getValue();
                } while (!grdVar.b(value, au7.f(au7.c(qjaVar, qjaVar.a.o(), zw3Var.h, zw3Var.f, (xk1) ((t97) obj3).getValue(), zw3Var.j, null), false, zw3Var.h, zw3Var.f)));
            case 7:
                wx3.H(obj);
                ((pda) this.Z).getIcon();
                ((Drawable) this.w0).setTint(-1);
                ((Drawable) obj3).setTint(-1);
                ((GradientDrawable) obj2).setTint(-1728053248);
                break;
            default:
                wx3.H(obj);
                pda pdaVar3 = (pda) this.Z;
                ((TextView) this.w0).setTextColor(pdaVar3.getText().e);
                ((TextView) obj3).setTextColor(pdaVar3.getText().f);
                ((Drawable) obj2).setTint(pdaVar3.getIcon().g);
                break;
        }
        return jueVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od1(Object obj, Object obj2, Drawable drawable, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.w0 = obj;
        this.Y = obj2;
        this.x0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ od1(Object obj, Object obj2, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Y = obj;
        this.x0 = obj2;
    }
}
