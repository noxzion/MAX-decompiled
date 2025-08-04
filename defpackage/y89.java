package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.Iterator;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public abstract class y89 {
    public static z89 a(byte[] bArr) throws ProtoException {
        Object next;
        try {
            Tasks.MsgReact msgReact = (Tasks.MsgReact) gr8.mergeFrom(new Tasks.MsgReact(), bArr);
            long j = msgReact.requestId;
            long j2 = msgReact.chatId;
            long j3 = msgReact.messageId;
            long j4 = msgReact.chatServerId;
            long j5 = msgReact.messageServerId;
            hk9 hk9Var = wr8.b;
            int i = msgReact.reactionType;
            hk9Var.getClass();
            Iterator it = wr8.X.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    next = null;
                    break;
                }
                next = u1Var.next();
                Iterator it2 = it;
                if (((wr8) next).a == i) {
                    break;
                }
                it = it2;
            }
            wr8 wr8Var = (wr8) next;
            if (wr8Var != null) {
                return new z89(j, j2, j3, j4, j5, new rr8(wr8Var, msgReact.reaction));
            }
            throw new IllegalArgumentException(wn6.h(i, "Unknown reactionType = "));
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}
