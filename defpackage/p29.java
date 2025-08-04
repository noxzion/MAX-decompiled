package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.List;
import java.util.NoSuchElementException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class p29 {
    public final t97 a;

    public p29(t97 t97Var) {
        this.a = t97Var;
    }

    public static List a(byte[] bArr) {
        try {
            Protos.MessageElements messageElements = new Protos.MessageElements();
            gr8.mergeFrom(messageElements, bArr);
            return gp8.a(messageElements);
        } catch (InvalidProtocolBufferNanoException e) {
            udd.s("MessagesTypeConverters", "InvalidProtocolBufferNanoException", e);
            return hw4.a;
        }
    }

    public static ls8 b(int i) {
        for (ls8 ls8Var : ls8.values()) {
            if (ls8Var.a == i) {
                return ls8Var;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public static byte[] d(yr8 yr8Var) {
        if (yr8Var == null) {
            return null;
        }
        byte[] bArr = b.a;
        Protos.MessageReactions messageReactions = new Protos.MessageReactions();
        List list = yr8Var.a;
        int size = list.size();
        Protos.MessageReactionWithCount[] messageReactionWithCountArr = new Protos.MessageReactionWithCount[size];
        for (int i = 0; i < size; i++) {
            xr8 xr8Var = (xr8) list.get(i);
            Protos.MessageReactionWithCount messageReactionWithCount = new Protos.MessageReactionWithCount();
            Protos.ReactionData reactionData = new Protos.ReactionData();
            reactionData.reaction = xr8Var.a.b.a.toString();
            reactionData.type = xr8Var.a.a.a;
            messageReactionWithCount.count = xr8Var.b;
            messageReactionWithCount.reaction = reactionData;
            messageReactionWithCountArr[i] = messageReactionWithCount;
        }
        messageReactions.reactions = messageReactionWithCountArr;
        messageReactions.totalCount = yr8Var.b;
        yyb yybVar = yr8Var.c;
        if (yybVar != null) {
            Protos.ReactionData reactionData2 = new Protos.ReactionData();
            reactionData2.reaction = yybVar.b.a.toString();
            reactionData2.type = yybVar.a.a;
            messageReactions.yourReaction = reactionData2;
        }
        return gr8.toByteArray(messageReactions);
    }

    public final yr8 c(byte[] bArr) {
        zr8 zr8Var = (zr8) this.a.getValue();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            return zr8Var.a(bArr);
        } catch (ProtoException e) {
            throw new RuntimeException(e);
        }
    }
}
