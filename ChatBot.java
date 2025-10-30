package com.pg.zk.chatbot;

import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.EventListener;
import org.zkoss.zk.ui.event.EventQueue;
import org.zkoss.zk.ui.event.EventQueues;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Label;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vbox;

public class ChatBot extends SelectorComposer<Component> implements EventListener<Event> {
	@Wire
	Vbox info;
	@Wire
	Textbox username, m1;

	@Override
	public void doAfterCompose(Component comp) throws Exception {
		// TODO Auto-generated method stub
		super.doAfterCompose(comp);
		EventQueue<Event> que = EventQueues.lookup("chat", EventQueues.APPLICATION, true);
		que.subscribe(this);
	}

	@Listen("onClick= #s1")
	public void post() {
		String text = username.getValue() + " --" + m1.getValue();
		EventQueue<Event> qq = EventQueues.lookup("chat", EventQueues.APPLICATION, true);
		Event e = new Event("onchat", null, text);
		qq.publish(e);
		m1.setValue("");
	}

	@Override
	public void onEvent(Event e) throws Exception {
		// TODO Auto-generated method stub

		Label l = new Label(e.getData().toString());
		l.setParent(info);
	}

}
