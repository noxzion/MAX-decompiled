package defpackage;

import java.util.List;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public abstract class am4 {
    public static j4a a(byte[] bArr, g15 g15Var) {
        Protos.MessageElement[] messageElementArr;
        if (bArr.length == 0) {
            return null;
        }
        try {
            gib gibVar = (gib) gr8.mergeFrom(new gib(), bArr);
            String str = gibVar.b;
            Protos.MessageElements messageElements = gibVar.i;
            h97 h97Var = new h97(str, (messageElements == null || (messageElementArr = messageElements.elements) == null || messageElementArr.length == 0) ? null : gp8.a(messageElements));
            long j = gibVar.k;
            long j2 = gibVar.d;
            Long lValueOf = j2 == 0 ? null : Long.valueOf(j2);
            long j3 = gibVar.c;
            Long lValueOf2 = j3 == 0 ? null : Long.valueOf(j3);
            long j4 = gibVar.h;
            return new j4a(j, h97Var, lValueOf, lValueOf2, j4 == 0 ? null : Long.valueOf(j4), gibVar.j, 64);
        } catch (Exception e) {
            udd.s(am4.class.getName(), "Can't parse draft", e);
            if (g15Var != null) {
                ((r4a) g15Var).c(new HandledException("Can't parse draft"), true);
            }
            return null;
        }
    }

    public static byte[] b(j4a j4aVar) {
        boolean z = j4aVar instanceof j4a;
        byte[] bArr = iu7.o;
        if (!z || j4aVar.d()) {
            return bArr;
        }
        gib gibVar = new gib();
        gibVar.k = j4aVar.a;
        h97 h97Var = j4aVar.b;
        if (!swb.B(h97Var)) {
            gibVar.b = h97Var.a;
            List list = h97Var.b;
            if (list != null && !list.isEmpty()) {
                gibVar.i = gp8.c(list);
            }
        }
        Long l = j4aVar.d;
        gibVar.c = l != null ? l.longValue() : 0L;
        Long l2 = j4aVar.c;
        gibVar.d = l2 != null ? l2.longValue() : 0L;
        Long l3 = j4aVar.e;
        gibVar.h = l3 != null ? l3.longValue() : 0L;
        gibVar.j = j4aVar.f;
        return gr8.toByteArray(gibVar);
    }
}
