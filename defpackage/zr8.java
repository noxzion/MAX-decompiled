package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class zr8 {
    public final int a;
    public final t97 b;
    public final t97 c;
    public final Context d;
    public final boolean e;

    public zr8(Context context, t97 t97Var, t97 t97Var2, rf4 rf4Var, int i) {
        this.a = i;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = context.getApplicationContext();
        this.e = rf4Var.b().compareTo(vf4.o) >= 0;
    }

    public final yr8 a(byte[] bArr) throws ProtoException {
        yyb yybVar;
        byte[] bArr2 = b.a;
        try {
            Protos.MessageReactions from = Protos.MessageReactions.parseFrom(bArr);
            ArrayList arrayList = new ArrayList();
            int length = from.reactions.length;
            for (int i = 0; i < length; i++) {
                Protos.ReactionData reactionData = from.reactions[i].reaction;
                int i2 = reactionData.type;
                zyb.b.getClass();
                arrayList.add(new xr8(new yyb(j06.d(i2), b(reactionData.reaction)), from.reactions[i].count));
            }
            int i3 = from.totalCount;
            Protos.ReactionData reactionData2 = from.yourReaction;
            if (reactionData2 == null) {
                yybVar = null;
            } else {
                int i4 = reactionData2.type;
                zyb.b.getClass();
                yybVar = new yyb(j06.d(i4), b(from.yourReaction.reaction));
            }
            return new yr8(arrayList, i3, yybVar);
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }

    public final ryb b(String str) throws Resources.NotFoundException {
        return new ryb(((nu4) this.b.getValue()).b(this.d.getResources().getDimensionPixelSize(this.a), str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [yr8] */
    public final LinkedHashMap c(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(ju7.S(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            vr8 vr8Var = (vr8) entry.getValue();
            if (vr8Var != null) {
                List<sr8> list = vr8Var.a;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                for (sr8 sr8Var : list) {
                    arrayList.add(new xr8(d(sr8Var.a), sr8Var.b));
                }
                rr8 rr8Var = vr8Var.c;
                yr8Var = new yr8(arrayList, vr8Var.b, rr8Var != null ? d(rr8Var) : null);
            }
            linkedHashMap.put(key, yr8Var);
        }
        return linkedHashMap;
    }

    public final yyb d(rr8 rr8Var) {
        j06 j06Var = zyb.b;
        int i = rr8Var.a.a;
        j06Var.getClass();
        return new yyb(j06.d(i), b(rr8Var.b));
    }
}
