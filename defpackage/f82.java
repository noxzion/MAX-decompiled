package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f82 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ b92 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f82(b92 b92Var, Continuation continuation) {
        super(2, continuation);
        this.Y = b92Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((f82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new f82(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            b92 b92Var = this.Y;
            String str = b92.O0;
            udc udcVarE = b92Var.e();
            this.X = 1;
            udcVarE.getClass();
            obj = r1g.g(udcVarE.a, new CancellationSignal(), new sdc(udcVarE, pec.a(0, "SELECT * FROM chat_folder WHERE isHiddenForAllFolder = 1"), 2), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        bs bsVar = new bs(0);
        EnumSet enumSetNoneOf = EnumSet.noneOf(r72.class);
        b92 b92Var2 = this.Y;
        for (hdc hdcVar : (List) obj) {
            String str2 = b92.O0;
            udc udcVarE2 = b92Var2.e();
            String str3 = hdcVar.a;
            udcVarE2.getClass();
            pec pecVarA = pec.a(1, "SELECT chatId FROM folder_and_chats WHERE folderId = ?");
            if (str3 == null) {
                pecVarA.W(1);
            } else {
                pecVarA.f(1, str3);
            }
            aec aecVar = udcVarE2.a;
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
                }
                cursorO.close();
                pecVarA.m();
                bsVar.addAll(arrayList);
                enumSetNoneOf.addAll(hdcVar.e);
            } catch (Throwable th) {
                cursorO.close();
                pecVarA.m();
                throw th;
            }
        }
        ep5 ep5VarA = ((hdc) this.Y.F0.getValue()).a(hw4.a, bsVar, enumSetNoneOf, (v6a) this.Y.o.getValue());
        this.Y.H0 = ep5VarA;
        this.Y.x0.put("all.chat.folder", ep5VarA);
        return ep5VarA;
    }
}
