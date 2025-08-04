package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class g82 extends l5e implements i26 {
    public final /* synthetic */ b92 X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g82(b92 b92Var, String str, Continuation continuation) {
        super(2, continuation);
        this.X = b92Var;
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new g82(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        hdc hdcVar;
        List listA;
        wx3.H(obj);
        String str = b92.O0;
        b92 b92Var = this.X;
        udc udcVarE = b92Var.e();
        udcVarE.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM chat_folder WHERE id = ?");
        String str2 = this.Y;
        if (str2 == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str2);
        }
        aec aecVar = udcVarE.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "title");
            int iO3 = gp0.o(cursorO, "emoji");
            int iO4 = gp0.o(cursorO, "order");
            int iO5 = gp0.o(cursorO, "filters");
            int iO6 = gp0.o(cursorO, "isHiddenForAllFolder");
            int iO7 = gp0.o(cursorO, "hideIfEmpty");
            int iO8 = gp0.o(cursorO, "elements");
            int iO9 = gp0.o(cursorO, "creatorId");
            int iO10 = gp0.o(cursorO, "filterSubjects");
            int iO11 = gp0.o(cursorO, "widgets");
            int iO12 = gp0.o(cursorO, "options");
            int iO13 = gp0.o(cursorO, "isRemoved");
            if (cursorO.moveToFirst()) {
                String string = cursorO.isNull(iO) ? null : cursorO.getString(iO);
                String string2 = cursorO.isNull(iO2) ? null : cursorO.getString(iO2);
                String string3 = cursorO.isNull(iO3) ? null : cursorO.getString(iO3);
                int i = cursorO.getInt(iO4);
                EnumSet enumSetM = kjd.M(cursorO.isNull(iO5) ? null : cursorO.getString(iO5));
                boolean z = cursorO.getInt(iO6) != 0;
                boolean z2 = cursorO.getInt(iO7) != 0;
                byte[] blob = cursorO.isNull(iO8) ? null : cursorO.getBlob(iO8);
                if (blob != null) {
                    Protos.MessageElements messageElements = new Protos.MessageElements();
                    gr8.mergeFrom(messageElements, blob);
                    listA = gp8.a(messageElements);
                } else {
                    listA = hw4.a;
                }
                hdcVar = new hdc(string, string2, string3, i, enumSetM, z, z2, listA, cursorO.isNull(iO9) ? null : Long.valueOf(cursorO.getLong(iO9)), kjd.t(cursorO.isNull(iO10) ? null : cursorO.getBlob(iO10)), kjd.v(cursorO.isNull(iO11) ? null : cursorO.getBlob(iO11)), kjd.u(cursorO.isNull(iO12) ? null : cursorO.getBlob(iO12)), cursorO.getInt(iO13) != 0);
            } else {
                hdcVar = null;
            }
            if (hdcVar == null) {
                return null;
            }
            ArrayList arrayListE = b92Var.e().e(str2);
            qw4 qw4Var = qw4.a;
            return hdcVar.a(arrayListE, qw4Var, qw4Var, (v6a) b92Var.o.getValue());
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }
}
