package defpackage;

import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d3e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ e3e Y;
    public final /* synthetic */ CharSequence Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3e(e3e e3eVar, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.Y = e3eVar;
        this.Z = charSequence;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((d3e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new d3e(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        List list;
        Object objU;
        SpannableStringBuilder spannableStringBuilder;
        Map linkedHashMap;
        Iterator it;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        CharSequence charSequence = this.Z;
        Object obj2 = null;
        e3e e3eVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            List listT = e3eVar.o.t(charSequence);
            if (listT.isEmpty()) {
                hcd hcdVar = e3eVar.I0;
                this.X = 1;
                return hcdVar.a(null, this) == pu3Var ? pu3Var : jueVar;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = listT.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(new Long(((ip8) it2.next()).a.a));
            }
            yha yhaVar = e3eVar.S0;
            if (yhaVar != null) {
                this.X = 2;
                objU = xs7.U(((n3a) ((pae) yhaVar.b)).a(), new o2e(yhaVar, linkedHashSet, null), this);
                if (objU == pu3Var) {
                    return pu3Var;
                }
                list = (List) objU;
            } else {
                list = null;
            }
        } else {
            if (i == 1) {
                wx3.H(obj);
            }
            if (i != 2) {
                if (i == 3) {
                    wx3.H(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objU = obj;
            list = (List) objU;
        }
        if (list == null) {
            list = hw4.a;
        }
        ul7 ul7Var = e3eVar.U0;
        ArrayList<x2e> arrayListD = ul7Var != null ? ul7Var.D(list) : null;
        z2e z2eVar = new z2e(e3eVar, 1);
        nu7 nu7Var = e3eVar.o;
        nu7Var.getClass();
        if (charSequence == null || h0e.c0(charSequence)) {
            spannableStringBuilder = null;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) nu7Var.b;
            spannableStringBuilder2.clear();
            spannableStringBuilder2.clearSpans();
            spannableStringBuilder2.append(charSequence);
            if (arrayListD != null) {
                int iS = ju7.S(q23.H(arrayListD, 10));
                if (iS < 16) {
                    iS = 16;
                }
                linkedHashMap = new LinkedHashMap(iS);
                for (x2e x2eVar : arrayListD) {
                    linkedHashMap.put(Long.valueOf(x2eVar.a), x2eVar);
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap == null) {
                linkedHashMap = iw4.a;
            }
            Iterator it3 = nu7Var.t(charSequence).iterator();
            while (it3.hasNext()) {
                ip8 ip8Var = (ip8) it3.next();
                int spanStart = spannableStringBuilder2.getSpanStart(ip8Var);
                int spanEnd = spannableStringBuilder2.getSpanEnd(ip8Var);
                if (spanStart == -1 || spanEnd == -1) {
                    it = it3;
                } else {
                    spannableStringBuilder2.subSequence(spanStart, spanEnd).toString();
                    Object[] spans = spannableStringBuilder2.getSpans(spanStart, spanEnd, Object.class);
                    int length = spans.length;
                    Object obj3 = obj2;
                    int i2 = 0;
                    while (i2 < length) {
                        Object obj4 = spans[i2];
                        Iterator it4 = it3;
                        if (obj3 == null && (obj4 instanceof ip8)) {
                            obj3 = obj4;
                        }
                        spannableStringBuilder2.removeSpan(obj4);
                        i2++;
                        it3 = it4;
                    }
                    it = it3;
                    x2e x2eVar2 = (x2e) linkedHashMap.get(Long.valueOf(ip8Var.a.a));
                    if (x2eVar2 != null) {
                        spannableStringBuilder2.setSpan(new s2e((s16) nu7Var.a, x2eVar2, new bk(11, z2eVar)), spanStart, spanEnd, 17);
                        ip8 ip8Var2 = (ip8) obj3;
                        if (ip8Var2 != null) {
                            spannableStringBuilder2.setSpan(ip8Var2, spanStart, spanEnd, 17);
                        }
                    }
                }
                it3 = it;
                obj2 = null;
            }
            spannableStringBuilder = spannableStringBuilder2;
        }
        hcd hcdVar2 = e3eVar.I0;
        this.X = 3;
        return hcdVar2.a(spannableStringBuilder, this) == pu3Var ? pu3Var : jueVar;
    }
}
