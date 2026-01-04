package fr.codecake.whatsappclone.messaging.domain.message.aggregate;

import fr.codecake.whatsappclone.messaging.domain.message.vo.ConversationPublicId;
import fr.codecake.whatsappclone.messaging.domain.message.vo.MessageContent;
import fr.codecake.whatsappclone.messaging.domain.message.vo.MessagePublicId;
import fr.codecake.whatsappclone.messaging.domain.message.vo.MessageSendState;
import fr.codecake.whatsappclone.messaging.domain.message.vo.MessageSentTime;
import fr.codecake.whatsappclone.messaging.domain.user.vo.UserPublicId;
import javax.annotation.processing.Generated;

@Generated("Jilt-1.5")
public class MessageBuilder {
  private MessageSentTime sentTime;

  private MessageContent content;

  private MessageSendState sendState;

  private MessagePublicId publicId;

  private UserPublicId sender;

  private ConversationPublicId conversationId;

  public static MessageBuilder message() {
    return new MessageBuilder();
  }

  public MessageBuilder sentTime(MessageSentTime sentTime) {
    this.sentTime = sentTime;
    return this;
  }

  public MessageBuilder content(MessageContent content) {
    this.content = content;
    return this;
  }

  public MessageBuilder sendState(MessageSendState sendState) {
    this.sendState = sendState;
    return this;
  }

  public MessageBuilder publicId(MessagePublicId publicId) {
    this.publicId = publicId;
    return this;
  }

  public MessageBuilder sender(UserPublicId sender) {
    this.sender = sender;
    return this;
  }

  public MessageBuilder conversationId(ConversationPublicId conversationId) {
    this.conversationId = conversationId;
    return this;
  }

  public Message build() {
    return new Message(sentTime, content, sendState, publicId, sender, conversationId);
  }
}
