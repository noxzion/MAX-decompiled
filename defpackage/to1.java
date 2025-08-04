package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import java.lang.Thread;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class to1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ to1(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.o = obj;
        this.b = obj2;
        this.c = obj3;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        SpannableString spannableStringF;
        boolean z = false;
        int i = 1;
        switch (this.a) {
            case 0:
                s16 s16Var = ((gpd) this.o).d;
                if (s16Var != null) {
                    s16Var.invoke();
                }
                k21 k21Var = (k21) ((l7c) this.b).a;
                if (k21Var != null) {
                    ((ep1) this.c).g(k21Var);
                }
                return jue.a;
            case 1:
                udd.q("CallEngineTag", ((ou3) this.o) + " conversation for answer is created " + ((Conversation) obj).getConversationId());
                k21 k21Var2 = (k21) ((l7c) this.b).a;
                if (k21Var2 != null) {
                    k77[] k77VarArr = ep1.K;
                    ((ep1) this.c).g(k21Var2);
                }
                return jue.a;
            case 2:
                i22 i22Var = (i22) this.o;
                boolean zH = i22Var.H();
                nn2 nn2Var = (nn2) this.b;
                if (zH) {
                    o62 o62Var = i22Var.b;
                    n00 n00Var = o62Var == null ? null : o62Var.T;
                    taf.o(nn2Var.c1, new em2(1, 0L, o62Var.a, n00Var != null ? n00Var.c : null));
                } else {
                    l05 l05Var = nn2Var.c1;
                    Long l = (Long) this.c;
                    taf.o(l05Var, new em2(6, l != null ? l.longValue() : 0L, 0L, null));
                }
                return jue.a;
            case 3:
                ((c23) this.o).Y0.invoke(new tv8((w13) this.b, ((MessageModel) this.c).a, (String) obj));
                return jue.a;
            case 4:
                ((c23) this.o).Y0.invoke(new tv8((w13) this.b, ((MessageModel) this.c).a, (String) obj));
                return jue.a;
            case 5:
                q1b q1bVarH = ((w6a) this.o).h((String) obj);
                return new q1b(udd.G(km4.y0.n((Context) this.c).g(), q1bVarH, udd.z(q1bVarH.a.toString(), ((yib) this.b).b)), q1bVarH.b);
            case 6:
                jg8 jg8Var = (jg8) this.o;
                gg8 gg8Var = (gg8) this.b;
                j93 j93Var = (j93) this.c;
                bf4 bf4Var = (bf4) obj;
                String str = (String) jg8Var.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "executeWithDetachableLooper", null);
                }
                String str2 = ((yf8) jg8Var.c).c;
                kqe kqeVarP = jg8Var.p(jg8Var.n(gg8Var), new ig8(gg8Var, jg8Var, bf4Var, 0));
                r7e r7eVar = bf4.c;
                Handler handler = new Handler(bf4Var.b, null);
                ((yf8) jg8Var.c).getClass();
                ((yf8) jg8Var.c).getClass();
                bg8 bg8Var = new bg8(handler, kqeVarP, 500L, 300000L, (e98) ((yf8) jg8Var.c).l);
                try {
                    kqeVarP.e(j93Var, str2);
                    bg8Var.b();
                    String str3 = (String) jg8Var.b;
                    fn6 fn6Var2 = udd.e;
                    if (fn6Var2 != null && fn6Var2.c()) {
                        fn6Var2.d(tn7.X, str3, "executeWithDetachableLooper, starting loop ...", null);
                    }
                } finally {
                    try {
                        return jue.a;
                    } finally {
                    }
                }
                if (!hhd.f(bf4Var.b.getThread(), Thread.currentThread())) {
                    throw new IllegalStateException("Illegal thread".toString());
                }
                Looper.loop();
                String str4 = (String) jg8Var.b;
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    fn6Var3.d(tn7.X, str4, "executeWithDetachableLooper, loop completed", null);
                }
                return jue.a;
            case 7:
                tf3 tf3Var = (tf3) obj;
                if (!tf3Var.w() && !((List) this.o).contains(tf3Var) && tf3Var.n() != ((lqc) ((cl8) ((l7c) this.b).a).Y).s() && tf3Var.n() == ((vo8) this.c).Y) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 8:
                vt7 vt7Var = (vt7) obj;
                vt7Var.a = (i22) this.o;
                vt7Var.c = (vo8) this.b;
                vt7Var.e = (o1b) this.c;
                return jue.a;
            case 9:
                String str5 = (String) obj;
                TextView textView = (TextView) this.o;
                String str6 = (String) this.b;
                if (textView != null) {
                    nqc nqcVar = nqc.a;
                    List<String> listE = nqcVar.r().e(str5, str6);
                    String strE = ehe.e(str5);
                    if (strE != null && strE.length() != 0 && textView.getPaint().measureText(strE) > textView.getMeasuredWidth()) {
                        String[] strArrL = nqcVar.r().l(strE);
                        if (!r1g.p(strE) && !ek8.J(listE) && strArrL != null && strArrL.length != 0) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < strArrL.length) {
                                    for (String str7 : listE) {
                                        if (!r1g.p(str7) && strArrL[i2].regionMatches(true, 0, str7, 0, str7.length())) {
                                            int iIndexOf = strE.indexOf(strArrL[i2]);
                                            if (i2 != 0 && iIndexOf > 10) {
                                                strE = "…" + strE.substring(Math.max(0, iIndexOf - 10));
                                            }
                                        }
                                    }
                                    i2++;
                                }
                            }
                        }
                    }
                    spannableStringF = udd.F(strE, nqc.a.r().d(strE.toString(), listE), km4.y0.r(textView));
                } else {
                    String strE2 = ehe.e(str5);
                    nqc nqcVar2 = nqc.a;
                    spannableStringF = udd.F(strE2, nqcVar2.r().d(strE2.toString(), nqcVar2.r().e(strE2, str6)), (pda) this.c);
                }
                return nqc.a.o().j.e(spannableStringF);
            case 10:
                Integer num = (Integer) this.c;
                int iIntValue = num != null ? num.intValue() : 5;
                duf dufVar = (duf) this.b;
                return new tda((String) this.o, (Thread.UncaughtExceptionHandler) dufVar.a, iIntValue, (eie) ((s16) dufVar.b).invoke());
            case 11:
                return ((p1b) ((n1b) this.o).b.getValue()).a((i22) this.c, (vo8) this.b);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                udc udcVar = (udc) this.o;
                udcVar.getClass();
                return udc.f(udcVar, (List) this.b, (Set) this.c, (Continuation) obj);
            case 13:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                View view = (View) this.o;
                float translationY = 1 - (view.getTranslationY() / (dh4.c().getDisplayMetrics().density * 4.0f));
                float translationY2 = view.getTranslationY() == 0.0f ? dh4.c().getDisplayMetrics().density * 4.0f : view.getTranslationY();
                float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(translationY2, 0.0f);
                valueAnimatorOfFloat.setDuration((long) (200 * translationY));
                valueAnimatorOfFloat.setInterpolator(zoc.B0);
                valueAnimatorOfFloat.addListener(new d50((zoc) this.b, (toc) this.c, view, i));
                valueAnimatorOfFloat.addUpdateListener(new gfc(view, animatedFraction, 1));
                valueAnimatorOfFloat.start();
                return valueAnimatorOfFloat;
            default:
                ((k26) this.o).invoke((View) obj, (xye) this.b, Integer.valueOf(((zye) this.c).h()));
                return jue.a;
        }
    }

    public /* synthetic */ to1(String str, pda pdaVar) {
        this.a = 9;
        this.o = null;
        this.b = str;
        this.c = pdaVar;
    }
}
