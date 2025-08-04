package defpackage;

import android.database.Cursor;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l82 extends l5e implements i26 {
    public final /* synthetic */ b92 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(b92 b92Var, String str, long j, Continuation continuation) {
        super(2, continuation);
        this.X = b92Var;
        this.Y = str;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((l82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new l82(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = b92.O0;
        udc udcVarE = this.X.e();
        udcVarE.getClass();
        pec pecVarA = pec.a(2, "SELECT COUNT(*) FROM folder_and_chats WHERE folderId = ? AND chatId = ?");
        String str2 = this.Y;
        if (str2 == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str2);
        }
        pecVarA.j(2, this.Z);
        aec aecVar = udcVarE.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            long j = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
            cursorO.close();
            pecVarA.m();
            return Boolean.valueOf(j != 0);
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }
}
