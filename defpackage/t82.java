package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class t82 extends l5e implements i26 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ s16 B0;
    public ArrayList X;
    public ArrayList Y;
    public b92 Z;
    public int w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ b92 y0;
    public final /* synthetic */ List z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t82(b92 b92Var, List list, boolean z, s16 s16Var, Continuation continuation) {
        super(2, continuation);
        this.y0 = b92Var;
        this.z0 = list;
        this.A0 = z;
        this.B0 = s16Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((t82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        t82 t82Var = new t82(this.y0, this.z0, this.A0, this.B0, continuation);
        t82Var.x0 = obj;
        return t82Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        ou3 ou3Var;
        ArrayList<ep5> arrayList;
        ArrayList arrayList2;
        Object objU;
        b92 b92Var;
        Iterator it;
        String string;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        jue jueVar = jue.a;
        boolean z = false;
        int i2 = 1;
        CancellationSignal cancellationSignal = null;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.x0;
            if (!n1g.A(ou3Var)) {
                return jueVar;
            }
            this.y0.I0.set(true);
            arrayList = new ArrayList();
            List list = this.z0;
            b92 b92Var2 = this.y0;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                hdc hdcVar = (hdc) it2.next();
                if (!n1g.A(ou3Var)) {
                    b92Var2.I0.set(z);
                    return jueVar;
                }
                udc udcVarE = b92Var2.e();
                String str = hdcVar.a;
                udcVarE.getClass();
                pec pecVarA = pec.a(i2, "SELECT * FROM folder_and_chats WHERE folderId = ?");
                if (str == null) {
                    pecVarA.W(i2);
                } else {
                    pecVarA.f(i2, str);
                }
                aec aecVar = udcVarE.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, cancellationSignal);
                try {
                    int iO = gp0.o(cursorO, ApiProtocol.PARAM_CHAT_ID);
                    int iO2 = gp0.o(cursorO, "folderId");
                    ArrayList arrayList3 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j = cursorO.getLong(iO);
                        if (cursorO.isNull(iO2)) {
                            it = it2;
                            string = null;
                        } else {
                            it = it2;
                            string = cursorO.getString(iO2);
                        }
                        arrayList3.add(new z22(j, string));
                        it2 = it;
                    }
                    Iterator it3 = it2;
                    cursorO.close();
                    pecVarA.m();
                    ArrayList arrayListE = b92Var2.e().e(hdcVar.a);
                    CharSequence charSequenceA = ((v6a) b92Var2.o.getValue()).a(hdcVar.b, hdcVar.h, 2, false, 0, true);
                    hw4 hw4Var = hw4.a;
                    bs bsVar = new bs((Collection) arrayListE);
                    qw4 qw4Var = qw4.a;
                    ?? r6 = hdcVar.h;
                    hw4 hw4Var2 = r6 == 0 ? hw4Var : r6;
                    Map map = hdcVar.j;
                    if (map == null) {
                        map = iw4.a;
                    }
                    Map map2 = map;
                    ?? r62 = hdcVar.k;
                    hw4 hw4Var3 = r62 == 0 ? hw4Var : r62;
                    ?? r63 = hdcVar.l;
                    arrayList.add(new ep5(hdcVar.a, charSequenceA, hdcVar.c, hdcVar.d, hw4Var, hdcVar.e, true, hdcVar.f, arrayListE, hdcVar.g, bsVar, qw4Var, qw4Var, hw4Var2, hdcVar.i, map2, hw4Var3, r63 == 0 ? qw4Var : r63));
                    b92Var2.y0.put(hdcVar.a, arrayList3);
                    it2 = it3;
                    z = false;
                    i2 = 1;
                    cancellationSignal = null;
                } catch (Throwable th) {
                    cursorO.close();
                    pecVarA.m();
                    throw th;
                }
            }
            if (!n1g.A(ou3Var)) {
                this.y0.I0.set(false);
                return jueVar;
            }
            if (arrayList.size() > 1) {
                Collections.sort(arrayList);
            }
            arrayList2 = new ArrayList(arrayList);
            b92 b92Var3 = this.y0;
            this.x0 = ou3Var;
            this.X = arrayList;
            this.Y = arrayList2;
            this.Z = b92Var3;
            this.w0 = 1;
            b92Var3.getClass();
            objU = xs7.U(b92Var3.Y, new f82(b92Var3, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
            b92Var = b92Var3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            b92Var = this.Z;
            arrayList2 = this.Y;
            arrayList = this.X;
            ou3Var = (ou3) this.x0;
            wx3.H(obj);
            objU = obj;
        }
        b92Var.H0 = (ep5) objU;
        yr yrVar = new yr(0);
        b92 b92Var4 = this.y0;
        for (ep5 ep5Var : arrayList) {
            if (!n1g.A(ou3Var)) {
                b92Var4.I0.set(false);
                return jueVar;
            }
            yrVar.put(ep5Var.a, ep5Var);
        }
        this.y0.x0 = new ConcurrentHashMap(yrVar);
        if (!n1g.A(ou3Var)) {
            this.y0.I0.set(false);
            return jueVar;
        }
        ep5 ep5Var2 = this.y0.H0;
        if (ep5Var2 != null) {
            this.y0.x0.put("all.chat.folder", ep5Var2);
            if (arrayList.isEmpty()) {
                arrayList.add(ep5Var2);
            } else {
                arrayList.add(0, ep5Var2);
            }
        }
        this.y0.X.m(null, arrayList);
        if (this.A0) {
            this.y0.B0.c(arrayList2);
        }
        s16 s16Var = this.B0;
        if (s16Var != null) {
            s16Var.invoke();
        }
        this.y0.I0.set(false);
        ArrayList arrayList4 = new ArrayList(this.y0.J0.values());
        this.y0.J0.clear();
        if (!arrayList4.isEmpty()) {
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                ((Runnable) it4.next()).run();
            }
        }
        return jueVar;
    }
}
