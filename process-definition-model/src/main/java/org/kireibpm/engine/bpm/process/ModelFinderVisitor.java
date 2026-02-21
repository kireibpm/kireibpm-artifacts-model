/**
 * Copyright (C) 2019 Bonitasoft S.A.
 * Bonitasoft, 32 rue Gustave Eiffel - 38000 Grenoble
 * This library is free software; you can redistribute it and/or modify it under the terms
 * of the GNU Lesser General Public License as published by the Free Software Foundation
 * version 2.1 of the License.
 * This library is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY;
 * without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU Lesser General Public License for more details.
 * You should have received a copy of the GNU Lesser General Public License along with this
 * program; if not, write to the Free Software Foundation, Inc., 51 Franklin Street, Fifth
 * Floor, Boston, MA 02110-1301, USA.
 **/
package org.kireibpm.engine.bpm.process;

import org.kireibpm.engine.bpm.businessdata.BusinessDataDefinition;
import org.kireibpm.engine.bpm.connector.ConnectorDefinition;
import org.kireibpm.engine.bpm.context.ContextEntry;
import org.kireibpm.engine.bpm.data.DataDefinition;
import org.kireibpm.engine.bpm.document.DocumentDefinition;
import org.kireibpm.engine.bpm.document.DocumentListDefinition;
import org.kireibpm.engine.bpm.flownode.ActivityDefinition;
import org.kireibpm.engine.bpm.flownode.CallActivityDefinition;
import org.kireibpm.engine.bpm.flownode.CatchEventDefinition;
import org.kireibpm.engine.bpm.flownode.CatchMessageEventTriggerDefinition;
import org.kireibpm.engine.bpm.flownode.CorrelationDefinition;
import org.kireibpm.engine.bpm.flownode.EventDefinition;
import org.kireibpm.engine.bpm.flownode.FlowElementContainerDefinition;
import org.kireibpm.engine.bpm.flownode.FlowNodeDefinition;
import org.kireibpm.engine.bpm.flownode.HumanTaskDefinition;
import org.kireibpm.engine.bpm.flownode.MessageEventTriggerDefinition;
import org.kireibpm.engine.bpm.flownode.MultiInstanceLoopCharacteristics;
import org.kireibpm.engine.bpm.flownode.ReceiveTaskDefinition;
import org.kireibpm.engine.bpm.flownode.SendTaskDefinition;
import org.kireibpm.engine.bpm.flownode.StandardLoopCharacteristics;
import org.kireibpm.engine.bpm.flownode.ThrowEventDefinition;
import org.kireibpm.engine.bpm.flownode.ThrowMessageEventTriggerDefinition;
import org.kireibpm.engine.bpm.flownode.TimerEventTriggerDefinition;
import org.kireibpm.engine.bpm.flownode.TransitionDefinition;
import org.kireibpm.engine.bpm.flownode.UserTaskDefinition;
import org.kireibpm.engine.bpm.userfilter.UserFilterDefinition;
import org.kireibpm.engine.expression.Expression;
import org.kireibpm.engine.operation.Operation;

/**
 * author Emmanuel Duchastenier
 */
public interface ModelFinderVisitor {

    void find(Expression expression, long modelId);

    void find(final DesignProcessDefinition designProcessDefinition, final long modelId);

    void find(final FlowNodeDefinition flowNodeDefinition, final long modelId);

    void find(FlowElementContainerDefinition flowElementContainerDefinition, long modelId);

    void find(ActivityDefinition activityDefinition, long modelId);

    void find(HumanTaskDefinition humanTaskDefinition, long modelId);

    void find(UserFilterDefinition userFilterDefinition, long modelId);

    void find(UserTaskDefinition userTaskDefinition, long modelId);

    void find(SendTaskDefinition sendTaskDefinition, long modelId);

    void find(ReceiveTaskDefinition receiveTaskDefinition, long modelId);

    void find(SubProcessDefinition subProcessDefinition, long modelId);

    void find(CallActivityDefinition callActivityDefinition, long modelId);

    void find(Operation operation, long modelId);

    void find(TransitionDefinition transition, long modelId);

    void find(StandardLoopCharacteristics standardLoopCharacteristics, long expressionDefinitionId);

    void find(MultiInstanceLoopCharacteristics multiInstanceLoopCharacteristics, long expressionDefinitionId);

    void find(BusinessDataDefinition businessDataDefinition, long modelId);

    void find(DataDefinition dataDefinition, long modelId);

    void find(CorrelationDefinition correlationDefinition, long modelId);

    void find(CatchMessageEventTriggerDefinition catchMessageEventTriggerDefinition, long modelId);

    void find(ThrowMessageEventTriggerDefinition throwMessageEventTriggerDefinition, long modelId);

    void find(MessageEventTriggerDefinition messageEventTriggerDefinition, long modelId);

    void find(TimerEventTriggerDefinition timerEventTriggerDefinition, long modelId);

    void find(ContextEntry contextEntry, long modelId);

    void find(EventDefinition eventDefinition, long modelId);

    void find(ThrowEventDefinition throwEventDefinition, long modelId);

    void find(CatchEventDefinition catchEventDefinition, long modelId);

    void find(DocumentDefinition documentDefinition, long modelId);

    void find(DocumentListDefinition documentListDefinition, long modelId);

    void find(ConnectorDefinition connectorDefinition, long modelId);
}
