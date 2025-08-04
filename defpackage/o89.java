package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.Tasks;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public abstract class o89 {
    public static p89 a(byte[] bArr) throws ProtoException {
        try {
            Tasks.MsgEdit msgEdit = (Tasks.MsgEdit) gr8.mergeFrom(new Tasks.MsgEdit(), bArr);
            Protos.Attaches attaches = msgEdit.oldAttaches;
            List list = attaches != null ? (List) b.e(attaches).a : null;
            Protos.MessageElements messageElements = msgEdit.oldElements;
            ArrayList arrayListA = messageElements != null ? gp8.a(messageElements) : null;
            long j = msgEdit.requestId;
            long j2 = msgEdit.chatId;
            long j3 = msgEdit.messageId;
            long j4 = msgEdit.chatServerId;
            long j5 = msgEdit.messageServerId;
            String str = msgEdit.text;
            String str2 = msgEdit.oldText;
            int i = msgEdit.oldStatus;
            ls8[] ls8VarArrValues = ls8.values();
            int length = ls8VarArrValues.length;
            int i2 = 0;
            while (i2 < length) {
                int i3 = length;
                ls8 ls8Var = ls8VarArrValues[i2];
                ls8[] ls8VarArr = ls8VarArrValues;
                if (ls8Var.a == i) {
                    return new p89(j, j2, j3, j4, j5, str, str2, ls8Var, list, arrayListA, msgEdit.editAttaches);
                }
                i2++;
                length = i3;
                ls8VarArrValues = ls8VarArr;
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (InvalidProtocolBufferNanoException e) {
            throw new ProtoException(e);
        }
    }
}
