package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public abstract class m1d {
    public static n1d a(byte[] bArr) throws ProtoException {
        try {
            Tasks.SyncChatHistory syncChatHistory = (Tasks.SyncChatHistory) gr8.mergeFrom(new Tasks.SyncChatHistory(), bArr);
            n1d n1dVar = new n1d(syncChatHistory.taskId, syncChatHistory.chatId, syncChatHistory.count, xhd.g(md4.o, Integer.valueOf(syncChatHistory.itemTypeId)));
            udd.q(n1dVar.Y, "parseFrom");
            return n1dVar;
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}
